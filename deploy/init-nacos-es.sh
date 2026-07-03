#!/usr/bin/env bash
# 幂等初始化：Nacos 配置 + ES 索引&数据 + RabbitMQ 拓扑
# 前提：docker compose 中间件已 healthy
set -e

echo ">> [1/3] 推送 Nacos 配置 livegoods.properties (group=livegoods)"
CONTENT='livegoods.nginx.host=https://picsum.photos/seed/
livegoods.redis.banner=lg:banner
livegoods.redis.hot=lg:hot:
livegoods.redis.recommendation=lg:recommendation:
livegoods.redis.details=lg:details:
livegoods.redis.yzm=lg:yzm:'
curl -s -X POST "http://127.0.0.1:8848/nacos/v1/cs/configs" \
  --data-urlencode "dataId=livegoods.properties" \
  --data-urlencode "group=livegoods" \
  --data-urlencode "type=properties" \
  --data-urlencode "content=$CONTENT" >/dev/null && echo "   ok"

echo ">> [2/3] 建 ES 索引 lg_index 并灌房源"
ES=http://127.0.0.1:9200
curl -s -X DELETE "$ES/lg_index" >/dev/null || true
curl -s -X PUT "$ES/lg_index" -H 'Content-Type: application/json' -d '{
  "settings":{"number_of_shards":1,"number_of_replicas":0},
  "mappings":{"properties":{
    "id":{"type":"keyword"},"title":{"type":"text","analyzer":"standard"},
    "rentType":{"type":"text","analyzer":"standard"},"houseType":{"type":"text","analyzer":"standard"},
    "img":{"type":"text","index":false},"price":{"type":"long"},"city":{"type":"keyword"}}}}' >/dev/null
# 从 MySQL 导出房源到 ES
docker exec lg-mysql mysql -uroot -plivegoods123 -N -e \
  "select id,title,rent_type,house_type,substring_index(imgs,',',1),price,city from livegoods.lg_house" 2>/dev/null \
| while IFS=$'\t' read -r id title rent htype img price city; do
    printf '{"index":{"_index":"lg_index","_id":"%s"}}\n' "$id"
    printf '{"id":"%s","title":"%s","rentType":"%s","houseType":"%s","img":"%s","price":%s,"city":"%s"}\n' \
      "$id" "$title" "$rent" "$htype" "$img" "$price" "$city"
  done | curl -s -X POST "$ES/_bulk" -H 'Content-Type: application/x-ndjson' --data-binary @- >/dev/null
curl -s -X POST "$ES/lg_index/_refresh" >/dev/null && echo "   ok"

echo ">> [3/3] 建 RabbitMQ 交换机/队列/绑定"
API=http://127.0.0.1:15672/api; VH=%2F; H='content-type: application/json'
curl -s -u guest:guest -X PUT "$API/exchanges/$VH/livegoods.exchange.seckill" -H "$H" -d '{"type":"direct","durable":true}' >/dev/null
curl -s -u guest:guest -X PUT "$API/exchanges/$VH/livegoods.exchange.order"   -H "$H" -d '{"type":"fanout","durable":true}' >/dev/null
curl -s -u guest:guest -X PUT "$API/queues/$VH/livegoods.queue.seckill" -H "$H" -d '{"durable":true}' >/dev/null
curl -s -u guest:guest -X PUT "$API/queues/$VH/livegoods.queue.order"   -H "$H" -d '{"durable":true}' >/dev/null
curl -s -u guest:guest -X POST "$API/bindings/$VH/e/livegoods.exchange.seckill/q/livegoods.queue.seckill" -H "$H" -d '{"routing_key":"livegoods.queue.seckill"}' >/dev/null
curl -s -u guest:guest -X POST "$API/bindings/$VH/e/livegoods.exchange.order/q/livegoods.queue.order" -H "$H" -d '{"routing_key":""}' >/dev/null
echo "   ok"
echo ">> 初始化完成"
