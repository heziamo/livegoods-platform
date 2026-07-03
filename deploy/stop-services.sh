#!/usr/bin/env bash
# 停止所有 livegoods 微服务（mvn spring-boot:run 及其 fork 的 JVM）
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
echo ">> 停止微服务进程..."
pkill -f 'spring-boot-maven-plugin:run' 2>/dev/null
pkill -f 'livegoods_frontend' 2>/dev/null
pkill -f 'livegoods_middleware' 2>/dev/null
pkill -f 'FrontendBannerApplication\|FrontendHotApplication\|FrontendSearchApplication\|FrontendDetailsApplication\|FrontendFeedbackApplication\|FrontendLoginApplication\|FrontendSeckillApplication\|FrontendOrderApplication\|GatewayApplication\|RabbitmqSeckillApplication' 2>/dev/null
echo "已发送停止信号。"
