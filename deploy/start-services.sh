#!/usr/bin/env bash
# 启动 livegoods 全部微服务（后台 mvn spring-boot:run），日志在 deploy/logs/<name>.log
set -e
export JAVA_HOME=${JAVA_HOME:-/opt/homebrew/Cellar/openjdk@17/17.0.19/libexec/openjdk.jdk/Contents/Home}
export PATH="$JAVA_HOME/bin:$PATH"
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
BE="$ROOT/backend"
LOGS="$ROOT/deploy/logs"
mkdir -p "$LOGS"
PIDF="$ROOT/deploy/logs/pids.txt"; : > "$PIDF"

# name:相对 backend 的模块路径
SERVICES=(
  "banner:livegoods_frontend/livegoods_frontend_banner"
  "hot:livegoods_frontend/livegoods_frontend_hot"
  "search:livegoods_frontend/livegoods_frontend_search"
  "details:livegoods_frontend/livegoods_frontend_details"
  "feedback:livegoods_frontend/livegoods_frontend_feedback"
  "login:livegoods_frontend/livegoods_frontend_login"
  "seckill:livegoods_frontend/livegoods_frontend_seckill"
  "order:livegoods_frontend/livegoods_frontend_order"
  "rabbitmq-seckill:livegoods_middlware/livegoods_middleware_rabbitmq_seckill"
  "gateway:livegoods_middlware/livegoods_middleware_gateway"
)

start_one() {
  local name="${1%%:*}"; local path="${1#*:}"
  local log="$LOGS/$name.log"
  echo ">> 启动 $name ..."
  ( cd "$BE/$path" && nohup mvn -q org.springframework.boot:spring-boot-maven-plugin:run > "$log" 2>&1 & echo "$name $!" >> "$PIDF" )
}

for s in "${SERVICES[@]}"; do
  start_one "$s"
  sleep 4
done
echo "全部已拉起，日志目录：$LOGS"
