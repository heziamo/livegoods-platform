# Livegoods 本机部署说明（Mac / Docker + 本地 JVM）

本目录是在本机 Mac 上「一键中间件 + 本地起微服务 + 前端」的部署套件。

## 一、组件与端口

| 组件 | 地址 | 说明 |
|------|------|------|
| 前端 (Vue2) | http://localhost:8000 | 入口。proxy `/api` → 网关 4006 |
| 网关 Gateway | http://localhost:4006 | 微服务统一入口 |
| MySQL 8 | localhost:3306 | 库 `livegoods`，root / `livegoods123` |
| Redis 7 | localhost:6379 | 缓存 + 验证码 |
| RabbitMQ | localhost:5672 / 管理台 15672 | guest / guest |
| Nacos | http://localhost:8848/nacos | 注册中心 + 配置中心（nacos/nacos） |
| Elasticsearch 7.17 | http://localhost:9200 | 索引 `lg_index` |
| Seata | localhost:8091 | AT 分布式事务（file 模式） |

微服务端口：banner 8081 / hot 8082 / search 8083 / details 8084 / feedback 8085 / login 8086 / seckill 8087 / order 8088 / gateway 4006 / rabbitmq-seckill(消费者，无 web 端口)。

## 二、启动顺序

```bash
cd deploy

# 1) 中间件（首次会拉镜像；Nacos 走 amd64 模拟）
docker compose up -d

# 2) 往 Nacos 推配置（仅首次，或容器数据被清空后）
./init-nacos-es.sh          # 见下方脚本，含 Nacos 配置 + ES 索引 + RabbitMQ 拓扑

# 3) 起 10 个微服务（后台 mvn spring-boot:run，日志在 deploy/logs/）
./start-services.sh

# 4) 起前端
cd ../frontend
NODE_OPTIONS=--openssl-legacy-provider npm run serve -- --port 8000
```

浏览器打开 http://localhost:8000

## 三、停止

```bash
cd deploy
./stop-services.sh      # 停微服务
docker compose stop     # 停中间件（保留数据）
# 或 docker compose down 连容器一起删（MySQL 数据在具名卷 lg-mysql-data 里保留）
```

## 四、部署时做过的修改（相对原始仓库）

1. **补密码占位符**：`livegoods_commons_mysql` 的 `YOUR_MYSQL_PASSWORD` → `livegoods123`；`livegoods_commons_amqp` 的 `YOUR_RABBITMQ_PASSWORD` → `guest`。
2. **修 logback bug**：10 个服务的 `logback.xml` 里 `<FileNamePattern>/server.%d.log</FileNamePattern>` 是硬编码根目录绝对路径（Mac 根目录只读会崩），改为相对路径 `logs/`。
3. **补种子数据**：原始 `sql/livegoods.sql` 只有 10 条评价、房源/轮播/热卖全空。`mysql-init/03-seed.sql` 补了 10 套房源、4 张轮播、8 个热卖商品（默认城市「北京」）。
4. **Seata undo_log**：`mysql-init/02-undo_log.sql` 补 AT 模式必需的 `undo_log` 表。
5. **Nacos 配置**：项目 5 个服务从配置中心读 `livegoods.properties`（group=livegoods），含 6 个 key（redis 前缀 + nginx 图片 host）。图片 host 设成 `https://picsum.photos/seed/`，配合种子数据里的图片路径可直出真实图片。
6. **RabbitMQ 拓扑**：原项目无队列声明代码（原来手动在 RabbitMQ 建）。已预建 `livegoods.exchange.seckill`(direct)+`livegoods.queue.seckill`、`livegoods.exchange.order`(fanout)+`livegoods.queue.order` 及绑定。
7. **ES**：用标准分词（非 IK 插件），中文按单字切分，搜索可用。

## 五、已验证的接口

- `/banner`、`/hotProduct?city=北京`、`/recommendation?city=北京`、`/details?id=1`、`/comment?id=1&page=0`
- `/search?city=北京&content=精装&page=0&size=10`（ES 搜索 + 高亮）
- `/sendyzm`（验证码写 Redis，key 前缀 `lg:yzm:`；无真实短信，登录时用 Redis 里的码）
- `/buytime?id=1`、`/buyaction?id=2&user=...`（秒杀：MQ 削峰 + 防超卖 + 异步建单，全链路通）
