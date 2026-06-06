# Livegoods 房屋租赁平台 · 微服务全栈项目

> 一个基于 **Spring Cloud Alibaba** 微服务架构的房屋租赁 / 海选预订平台，包含完整的 Vue 前端、Spring Cloud 后端、数据库脚本与接口文档。核心业务覆盖商品浏览、全文搜索、详情缓存、登录鉴权、**秒杀预订（消息削峰 + 防超卖）**、订单与评价。

---

## 技术栈

### 后端

| 类别 | 技术选型 |
|------|----------|
| 基础框架 | Spring Boot 3.1.2 / Spring Cloud 2022 / **JDK 17** |
| 微服务治理 | Spring Cloud Alibaba、**Nacos**（注册中心 + 配置中心）、**Dubbo 3** RPC |
| 网关 | Spring Cloud **Gateway** + LoadBalancer |
| 分布式事务 | **Seata**（AT 模式，`@GlobalTransactional`） |
| 消息队列 | **RabbitMQ**（秒杀削峰、异步下单） |
| 缓存 | **Redis**（房屋详情缓存、预减库存） |
| 搜索 | **Elasticsearch**（房源全文检索） |
| 持久层 | MyBatis + MySQL 8 |

### 前端

Vue 2 · Vue Router · Vuex · Element UI · axios · Swiper（移动端 H5，含本地 mock server 可独立运行）

---

## 系统架构

```
                         ┌─────────────────────────┐
                         │   Vue2 前端 (H5 移动端)   │
                         └────────────┬────────────┘
                                      │ HTTP /api/**
                         ┌────────────▼────────────┐
                         │   Spring Cloud Gateway   │  统一入口 / 路由 / 负载均衡
                         └────────────┬────────────┘
                                      │
          ┌──────────────┬───────────┼───────────┬──────────────┐
          ▼              ▼           ▼           ▼              ▼
      ┌────────┐   ┌─────────┐  ┌────────┐  ┌────────┐    ┌─────────┐
      │ banner │   │ details │  │ search │  │ login  │    │ seckill │  …
      │ 轮播   │   │ 详情    │  │ 搜索   │  │ 登录   │    │ 秒杀    │
      └────────┘   └────┬────┘  └───┬────┘  └────────┘    └────┬────┘
                        │           │                          │
              Dubbo RPC │           │ ES                       │ 同步 MQ 占位
                        ▼           ▼                          ▼
                   ┌─────────┐  ┌──────────┐          ┌──────────────────┐
                   │  Redis  │  │ Elastic  │          │ RabbitMQ 削峰队列 │
                   │  缓存   │  │ search   │          └────────┬─────────┘
                   └─────────┘  └──────────┘                   │ 消费：双重校验扣库存
                                                               ▼ 异步建单
      ┌──────────────────── 服务注册/配置 ────────────────────┐  ┌────────┐
      │                      Nacos                            │  │ order  │── Seata ──▶ MySQL
      └───────────────────────────────────────────────────────┘  └────────┘
```

### 秒杀核心链路（防超卖 + 削峰）

1. 前端请求 `/buyaction` → 秒杀服务 `convertSendAndReceive` **同步发 MQ** 占位（带超时，避免线程长阻塞）；
2. 秒杀消费者收到消息后**双重校验**：先查 Redis 详情缓存的 `buy` 标记，再查 DB `buy` 字段，最后 `UPDATE ... WHERE buy=0` 原子扣减，杜绝超卖；
3. 扣减成功后清理并重建详情缓存，再向订单交换机**异步发消息建单**，下单与扣库存解耦。

---

## 模块结构

```
livegoods-platform/
├── backend/                       # Spring Cloud 后端（Maven 多模块）
│   ├── livegoods_commons/         # 公共组件：nacos / dubbo / redis / seata / amqp / mysql / vo / utils
│   ├── livegoods_pojo/            # 实体类：house / order / feedback / banner / product / loginLog ...
│   ├── livegoods_api/             # Dubbo 服务接口层（8 个业务接口）
│   ├── livegoods_frontend/        # 业务服务实现层（banner/details/search/hot/login/order/feedback/seckill）
│   └── livegoods_middlware/       # 网关 + 秒杀 RabbitMQ 消费者
├── frontend/                      # Vue2 前端 + mock server
├── sql/livegoods.sql              # 数据库建表脚本 + 种子数据（6 张表）
└── docs/开发接口文档.docx          # 接口文档
```

### 数据库表（`sql/livegoods.sql`）

`lg_house` 房源 · `lg_order` 订单 · `lg_feedback` 评价 · `lg_banner` 轮播 · `lg_product` 热卖商品 · `lg_login_log` 登录日志

---

## 本地启动

### 前置中间件
需要本地或 Docker 起：MySQL 8、Redis、RabbitMQ、Elasticsearch、Nacos、Seata Server。

```bash
# 1. 初始化数据库
mysql -uroot -p < sql/livegoods.sql

# 2. 启动 Nacos / Seata / RabbitMQ / Redis / ES（略，见各自官方文档）

# 3. 后端：根目录 install 后按需启动各微服务
cd backend && mvn clean install -DskipTests
#   依次启动网关、各业务服务的 *Application 启动类

# 4. 前端
cd frontend
npm install
npm run serve        # 仅前端
# 或 npm run start   # 前端 + 本地 mock server
```

---

## 说明

本项目用于个人微服务架构学习与实践，完整打通了「Vue 前端 → 网关 → 微服务 → Dubbo 互调 → MySQL/Redis/ES/RabbitMQ」的全链路。
