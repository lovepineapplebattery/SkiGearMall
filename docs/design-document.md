# 滑雪装备商城系统设计文档

版本：V1.0  
日期：2026-08-27  
技术栈：Spring Boot + MyBatis + MySQL  
项目名称：SkiGearMall

## 1. 项目概述

### 1.1 项目背景

随着冰雪运动普及，用户对滑雪板、滑雪服、护具、头盔、雪镜、手套等滑雪装备的线上购买需求不断增加。本项目拟开发一个面向普通消费者和商城管理员的滑雪装备商城系统，实现商品浏览、分类检索、购物车、订单支付模拟、用户管理、商品管理、库存管理等核心功能。

### 1.2 项目目标

本系统目标是完成一个结构清晰、功能完整、易于维护的 B/S 架构商城系统，满足课程设计、团队协作开发和后续演示要求。

主要目标包括：

- 为用户提供滑雪装备浏览、搜索、加入购物车、下单、查看订单等功能。
- 为管理员提供商品、分类、库存、订单、用户等后台管理功能。
- 使用 Spring Boot 构建后端服务，MyBatis 完成数据库访问，MySQL 持久化业务数据。
- 通过 Git 完成五人协作开发流程，包括分支开发、提交记录、合并和冲突处理说明。
- 输出配套文档，包括设计文档、产品原型、测试文档和协作说明。

### 1.3 用户角色

| 角色 | 说明 | 主要功能 |
| --- | --- | --- |
| 游客 | 未登录用户 | 浏览商品、搜索商品、查看商品详情、注册、登录 |
| 普通用户 | 已登录消费者 | 管理个人信息、购物车、下单、查看订单、取消订单 |
| 管理员 | 商城后台维护人员 | 用户管理、商品管理、分类管理、库存管理、订单管理 |

## 2. 需求分析

### 2.1 前台用户功能

#### 2.1.1 注册与登录

- 用户可以通过手机号、用户名、密码完成注册。
- 用户可以使用用户名和密码登录系统。
- 登录成功后系统返回用户身份信息和登录状态。
- 密码需要加密存储，禁止明文保存。

#### 2.1.2 商品浏览

- 用户可以查看商品列表。
- 用户可以按照商品分类浏览商品。
- 用户可以根据关键词搜索商品。
- 用户可以按照价格、销量、上架时间等条件排序。
- 用户可以查看商品详情，包括图片、名称、价格、库存、参数和描述。

#### 2.1.3 购物车

- 用户可以将商品加入购物车。
- 用户可以修改购物车商品数量。
- 用户可以删除购物车商品。
- 用户可以勾选商品进行结算。
- 系统需要校验商品库存是否充足。

#### 2.1.4 订单管理

- 用户可以从购物车生成订单。
- 订单生成后扣减库存。
- 用户可以查看订单列表和订单详情。
- 用户可以取消未支付订单。
- 系统支持模拟支付，将订单状态从“待支付”改为“待发货”。

#### 2.1.5 个人中心

- 用户可以查看和修改个人资料。
- 用户可以维护收货地址。
- 用户可以查看历史订单。

### 2.2 后台管理功能

#### 2.2.1 管理员登录

- 管理员通过后台登录入口登录。
- 系统根据角色判断是否允许访问后台接口。

#### 2.2.2 商品管理

- 新增商品。
- 修改商品信息。
- 上架和下架商品。
- 删除商品。
- 上传或维护商品图片地址。
- 维护商品价格、库存、品牌、规格、适用人群等信息。

#### 2.2.3 分类管理

- 新增商品分类。
- 修改分类名称和排序。
- 启用或禁用分类。
- 删除无商品绑定的分类。

#### 2.2.4 订单管理

- 查看全部订单。
- 根据订单编号、用户、状态、时间筛选订单。
- 修改订单状态，例如发货、完成、取消。
- 查看订单明细。

#### 2.2.5 用户管理

- 查看用户列表。
- 启用或禁用用户账号。
- 重置用户基础信息。

## 3. 总体设计

### 3.1 系统架构

系统采用前后端分离或轻量模板页面均可支持的三层架构，后端以 RESTful API 为主。

```text
用户浏览器 / 前端页面
        |
        | HTTP / JSON
        v
Spring Boot Controller 层
        |
        v
Service 业务层
        |
        v
MyBatis Mapper 数据访问层
        |
        v
MySQL 数据库
```

### 3.2 后端分层设计

| 层级 | 包名示例 | 职责 |
| --- | --- | --- |
| Controller | `com.skigear.mall.controller` | 接收请求、参数校验、返回统一响应 |
| Service | `com.skigear.mall.service` | 处理业务逻辑、事务控制 |
| Mapper | `com.skigear.mall.mapper` | MyBatis 数据访问接口 |
| Entity | `com.skigear.mall.entity` | 数据库实体对象 |
| DTO | `com.skigear.mall.dto` | 请求和响应传输对象 |
| VO | `com.skigear.mall.vo` | 页面展示对象 |
| Config | `com.skigear.mall.config` | 跨域、安全、MyBatis、拦截器配置 |
| Common | `com.skigear.mall.common` | 统一响应、异常、常量、工具类 |

### 3.3 技术选型

| 技术 | 版本建议 | 用途 |
| --- | --- | --- |
| JDK | 17 | Java 运行环境 |
| Spring Boot | 3.x | 后端主框架 |
| MyBatis | 3.x / mybatis-spring-boot-starter | ORM / SQL 映射 |
| MySQL | 8.x | 关系型数据库 |
| Maven | 3.8+ | 项目依赖管理 |
| Lombok | 最新稳定版 | 简化实体类代码 |
| Spring Validation | 随 Spring Boot | 参数校验 |
| JWT | jjwt 或 hutool-jwt | 登录认证 |
| Git | 最新稳定版 | 团队协作和版本管理 |

## 4. 功能模块设计

### 4.1 用户模块

#### 4.1.1 模块职责

- 处理用户注册、登录、退出。
- 维护用户个人信息。
- 判断用户角色和账号状态。

#### 4.1.2 主要接口

| 接口 | 方法 | 说明 |
| --- | --- | --- |
| `/api/user/register` | POST | 用户注册 |
| `/api/user/login` | POST | 用户登录 |
| `/api/user/profile` | GET | 查询个人资料 |
| `/api/user/profile` | PUT | 修改个人资料 |
| `/api/admin/users` | GET | 管理员查询用户列表 |
| `/api/admin/users/{id}/status` | PUT | 管理员启用或禁用用户 |

### 4.2 商品模块

#### 4.2.1 模块职责

- 商品列表查询。
- 商品详情查询。
- 商品新增、修改、上下架。
- 商品库存维护。

#### 4.2.2 商品核心字段

- 商品名称
- 商品分类
- 商品品牌
- 商品价格
- 商品库存
- 商品主图
- 商品详情
- 适用人群
- 商品规格
- 上架状态

#### 4.2.3 主要接口

| 接口 | 方法 | 说明 |
| --- | --- | --- |
| `/api/products` | GET | 商品分页列表 |
| `/api/products/{id}` | GET | 商品详情 |
| `/api/admin/products` | POST | 新增商品 |
| `/api/admin/products/{id}` | PUT | 修改商品 |
| `/api/admin/products/{id}` | DELETE | 删除商品 |
| `/api/admin/products/{id}/status` | PUT | 商品上架或下架 |

### 4.3 分类模块

#### 4.3.1 模块职责

- 商品分类展示。
- 分类新增、修改、删除。
- 分类排序和状态维护。

#### 4.3.2 主要接口

| 接口 | 方法 | 说明 |
| --- | --- | --- |
| `/api/categories` | GET | 查询启用分类 |
| `/api/admin/categories` | GET | 查询全部分类 |
| `/api/admin/categories` | POST | 新增分类 |
| `/api/admin/categories/{id}` | PUT | 修改分类 |
| `/api/admin/categories/{id}` | DELETE | 删除分类 |

### 4.4 购物车模块

#### 4.4.1 模块职责

- 添加商品到购物车。
- 修改购买数量。
- 删除购物车商品。
- 查询当前用户购物车。

#### 4.4.2 主要接口

| 接口 | 方法 | 说明 |
| --- | --- | --- |
| `/api/cart` | GET | 查询购物车 |
| `/api/cart` | POST | 添加商品到购物车 |
| `/api/cart/{id}` | PUT | 修改购物车商品数量 |
| `/api/cart/{id}` | DELETE | 删除购物车商品 |
| `/api/cart/clear` | DELETE | 清空购物车 |

### 4.5 订单模块

#### 4.5.1 模块职责

- 从购物车创建订单。
- 生成订单编号。
- 保存订单主表和订单明细。
- 扣减库存。
- 维护订单状态。

#### 4.5.2 订单状态

| 状态码 | 状态名称 | 说明 |
| --- | --- | --- |
| 0 | 已取消 | 用户或管理员取消 |
| 1 | 待支付 | 订单已创建但未支付 |
| 2 | 待发货 | 支付成功，等待管理员发货 |
| 3 | 待收货 | 管理员已发货 |
| 4 | 已完成 | 用户确认收货或系统完成 |

#### 4.5.3 主要接口

| 接口 | 方法 | 说明 |
| --- | --- | --- |
| `/api/orders` | POST | 创建订单 |
| `/api/orders` | GET | 查询当前用户订单 |
| `/api/orders/{id}` | GET | 查询订单详情 |
| `/api/orders/{id}/cancel` | PUT | 取消订单 |
| `/api/orders/{id}/pay` | PUT | 模拟支付 |
| `/api/admin/orders` | GET | 管理员查询订单 |
| `/api/admin/orders/{id}/ship` | PUT | 管理员发货 |

### 4.6 地址模块

#### 4.6.1 模块职责

- 管理用户收货地址。
- 创建订单时选择收货地址。
- 支持默认地址设置。

#### 4.6.2 主要接口

| 接口 | 方法 | 说明 |
| --- | --- | --- |
| `/api/addresses` | GET | 查询地址列表 |
| `/api/addresses` | POST | 新增地址 |
| `/api/addresses/{id}` | PUT | 修改地址 |
| `/api/addresses/{id}` | DELETE | 删除地址 |
| `/api/addresses/{id}/default` | PUT | 设置默认地址 |

## 5. 数据库设计

### 5.1 数据库命名

数据库名称：`ski_gear_mall`

字符集：`utf8mb4`

排序规则：`utf8mb4_general_ci`

### 5.2 表结构设计

#### 5.2.1 用户表 `sys_user`

| 字段名 | 类型 | 约束 | 说明 |
| --- | --- | --- | --- |
| id | BIGINT | PK, AUTO_INCREMENT | 用户 ID |
| username | VARCHAR(50) | NOT NULL, UNIQUE | 用户名 |
| password | VARCHAR(100) | NOT NULL | 加密密码 |
| phone | VARCHAR(20) | UNIQUE | 手机号 |
| email | VARCHAR(100) |  | 邮箱 |
| avatar | VARCHAR(255) |  | 头像 |
| role | TINYINT | NOT NULL | 角色：0 用户，1 管理员 |
| status | TINYINT | NOT NULL | 状态：0 禁用，1 正常 |
| create_time | DATETIME | NOT NULL | 创建时间 |
| update_time | DATETIME | NOT NULL | 更新时间 |

#### 5.2.2 商品分类表 `product_category`

| 字段名 | 类型 | 约束 | 说明 |
| --- | --- | --- | --- |
| id | BIGINT | PK, AUTO_INCREMENT | 分类 ID |
| name | VARCHAR(50) | NOT NULL | 分类名称 |
| sort_order | INT | DEFAULT 0 | 排序 |
| status | TINYINT | DEFAULT 1 | 状态：0 禁用，1 启用 |
| create_time | DATETIME | NOT NULL | 创建时间 |
| update_time | DATETIME | NOT NULL | 更新时间 |

#### 5.2.3 商品表 `product`

| 字段名 | 类型 | 约束 | 说明 |
| --- | --- | --- | --- |
| id | BIGINT | PK, AUTO_INCREMENT | 商品 ID |
| category_id | BIGINT | FK | 分类 ID |
| name | VARCHAR(100) | NOT NULL | 商品名称 |
| brand | VARCHAR(50) |  | 品牌 |
| price | DECIMAL(10,2) | NOT NULL | 商品价格 |
| stock | INT | NOT NULL | 库存数量 |
| sales | INT | DEFAULT 0 | 销量 |
| main_image | VARCHAR(255) |  | 商品主图 |
| description | TEXT |  | 商品描述 |
| specification | VARCHAR(255) |  | 规格参数 |
| target_user | VARCHAR(50) |  | 适用人群 |
| status | TINYINT | DEFAULT 1 | 状态：0 下架，1 上架 |
| create_time | DATETIME | NOT NULL | 创建时间 |
| update_time | DATETIME | NOT NULL | 更新时间 |

#### 5.2.4 购物车表 `shopping_cart`

| 字段名 | 类型 | 约束 | 说明 |
| --- | --- | --- | --- |
| id | BIGINT | PK, AUTO_INCREMENT | 购物车项 ID |
| user_id | BIGINT | FK, NOT NULL | 用户 ID |
| product_id | BIGINT | FK, NOT NULL | 商品 ID |
| quantity | INT | NOT NULL | 商品数量 |
| selected | TINYINT | DEFAULT 1 | 是否选中 |
| create_time | DATETIME | NOT NULL | 创建时间 |
| update_time | DATETIME | NOT NULL | 更新时间 |

#### 5.2.5 地址表 `user_address`

| 字段名 | 类型 | 约束 | 说明 |
| --- | --- | --- | --- |
| id | BIGINT | PK, AUTO_INCREMENT | 地址 ID |
| user_id | BIGINT | FK, NOT NULL | 用户 ID |
| receiver_name | VARCHAR(50) | NOT NULL | 收货人 |
| receiver_phone | VARCHAR(20) | NOT NULL | 收货电话 |
| province | VARCHAR(50) | NOT NULL | 省份 |
| city | VARCHAR(50) | NOT NULL | 城市 |
| district | VARCHAR(50) | NOT NULL | 区县 |
| detail_address | VARCHAR(255) | NOT NULL | 详细地址 |
| is_default | TINYINT | DEFAULT 0 | 是否默认地址 |
| create_time | DATETIME | NOT NULL | 创建时间 |
| update_time | DATETIME | NOT NULL | 更新时间 |

#### 5.2.6 订单表 `order_info`

| 字段名 | 类型 | 约束 | 说明 |
| --- | --- | --- | --- |
| id | BIGINT | PK, AUTO_INCREMENT | 订单 ID |
| order_no | VARCHAR(64) | NOT NULL, UNIQUE | 订单编号 |
| user_id | BIGINT | FK, NOT NULL | 用户 ID |
| address_id | BIGINT | FK | 地址 ID |
| total_amount | DECIMAL(10,2) | NOT NULL | 订单总金额 |
| pay_amount | DECIMAL(10,2) | NOT NULL | 实付金额 |
| status | TINYINT | NOT NULL | 订单状态 |
| receiver_name | VARCHAR(50) | NOT NULL | 收货人快照 |
| receiver_phone | VARCHAR(20) | NOT NULL | 收货电话快照 |
| receiver_address | VARCHAR(255) | NOT NULL | 收货地址快照 |
| pay_time | DATETIME |  | 支付时间 |
| ship_time | DATETIME |  | 发货时间 |
| finish_time | DATETIME |  | 完成时间 |
| create_time | DATETIME | NOT NULL | 创建时间 |
| update_time | DATETIME | NOT NULL | 更新时间 |

#### 5.2.7 订单明细表 `order_item`

| 字段名 | 类型 | 约束 | 说明 |
| --- | --- | --- | --- |
| id | BIGINT | PK, AUTO_INCREMENT | 明细 ID |
| order_id | BIGINT | FK, NOT NULL | 订单 ID |
| order_no | VARCHAR(64) | NOT NULL | 订单编号 |
| product_id | BIGINT | FK, NOT NULL | 商品 ID |
| product_name | VARCHAR(100) | NOT NULL | 商品名称快照 |
| product_image | VARCHAR(255) |  | 商品图片快照 |
| product_price | DECIMAL(10,2) | NOT NULL | 商品单价快照 |
| quantity | INT | NOT NULL | 购买数量 |
| total_price | DECIMAL(10,2) | NOT NULL | 明细总价 |
| create_time | DATETIME | NOT NULL | 创建时间 |

### 5.3 表关系说明

- 一个用户可以拥有多个收货地址。
- 一个用户可以拥有多个购物车项。
- 一个用户可以创建多个订单。
- 一个订单包含多个订单明细。
- 一个分类包含多个商品。
- 商品可以被多个订单明细引用。

## 6. 关键业务流程

### 6.1 用户下单流程

```text
用户登录
  -> 浏览商品
  -> 加入购物车
  -> 选择购物车商品
  -> 选择收货地址
  -> 校验库存
  -> 创建订单
  -> 写入订单主表
  -> 写入订单明细表
  -> 扣减商品库存
  -> 清理已结算购物车项
  -> 返回订单编号
```

### 6.2 模拟支付流程

```text
用户进入订单详情
  -> 点击支付
  -> 校验订单归属和订单状态
  -> 修改订单状态为待发货
  -> 记录支付时间
```

### 6.3 管理员发货流程

```text
管理员登录后台
  -> 查询待发货订单
  -> 查看订单详情
  -> 点击发货
  -> 修改订单状态为待收货
  -> 记录发货时间
```

## 7. 接口设计规范

### 7.1 统一响应格式

```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

### 7.2 常见响应码

| 状态码 | 说明 |
| --- | --- |
| 200 | 请求成功 |
| 400 | 参数错误 |
| 401 | 未登录或登录过期 |
| 403 | 无权限 |
| 404 | 资源不存在 |
| 500 | 系统异常 |

### 7.3 分页响应格式

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "records": [],
    "total": 100,
    "pageNum": 1,
    "pageSize": 10
  }
}
```

## 8. 权限与安全设计

### 8.1 登录认证

- 用户登录成功后生成 Token。
- 前端请求需要在 Header 中携带 `Authorization`。
- 后端通过拦截器校验 Token 是否有效。

### 8.2 权限控制

- 普通用户只能访问前台用户接口。
- 管理员可以访问 `/api/admin/**` 接口。
- 订单、地址、购物车接口需要校验资源归属，防止越权访问。

### 8.3 密码安全

- 密码使用 BCrypt 或其他安全散列算法加密存储。
- 登录时比较加密后的密码。
- 禁止在日志中输出用户密码。

### 8.4 数据校验

- 注册、登录、下单等接口需要参数校验。
- 商品价格不能小于 0。
- 库存不能小于 0。
- 购买数量必须大于 0。

## 9. 异常处理设计

系统使用全局异常处理器统一捕获异常。

| 异常类型 | 处理方式 |
| --- | --- |
| 参数校验异常 | 返回 400 和具体字段错误 |
| 登录异常 | 返回 401 |
| 权限异常 | 返回 403 |
| 业务异常 | 返回业务错误码和提示信息 |
| 系统异常 | 返回 500，记录错误日志 |

## 10. 项目目录设计

```text
SkiGearMall
├── docs
│   ├── design-document.md
│   ├── prototype-document.md
│   └── test-document.md
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── skigear
│   │   │           └── mall
│   │   │               ├── SkiGearMallApplication.java
│   │   │               ├── common
│   │   │               ├── config
│   │   │               ├── controller
│   │   │               ├── dto
│   │   │               ├── entity
│   │   │               ├── exception
│   │   │               ├── mapper
│   │   │               ├── service
│   │   │               └── vo
│   │   └── resources
│   │       ├── application.yml
│   │       ├── mapper
│   │       └── sql
│   │           ├── schema.sql
│   │           └── data.sql
│   └── test
│       └── java
└── pom.xml
```

## 11. 五人团队分工设计

| 成员 | 分工 | 主要产出 |
| --- | --- | --- |
| 成员 A | 项目负责人 / Git 管理 / 公共框架 | 项目初始化、统一响应、异常处理、权限拦截、合并代码 |
| 成员 B | 用户与权限模块 | 注册、登录、个人中心、用户管理 |
| 成员 C | 商品与分类模块 | 商品 CRUD、分类 CRUD、商品查询 |
| 成员 D | 购物车与订单模块 | 购物车、下单、订单状态流转 |
| 成员 E | 文档、测试与前端页面 | 设计文档、原型文档、测试文档、接口测试、页面联调 |

## 12. Git 协作设计

### 12.1 分支策略

```text
main        稳定分支，用于最终提交和演示
develop     开发集成分支
feature/*   功能开发分支
bugfix/*    缺陷修复分支
docs/*      文档分支
```

### 12.2 分支示例

| 分支名 | 负责人 | 内容 |
| --- | --- | --- |
| `feature/common-framework` | 成员 A | 公共框架、统一响应、异常处理 |
| `feature/user-auth` | 成员 B | 用户注册登录和权限 |
| `feature/product-category` | 成员 C | 商品和分类 |
| `feature/cart-order` | 成员 D | 购物车和订单 |
| `docs/project-documents` | 成员 E | 设计文档、原型文档、测试文档 |

### 12.3 提交流程

```text
git checkout develop
git pull origin develop
git checkout -b feature/user-auth

# 完成功能开发后
git add .
git commit -m "feat: complete user register and login"
git push origin feature/user-auth

# 发起 Pull Request
# 代码评审通过后合并到 develop
```

### 12.4 Commit 规范

| 类型 | 说明 | 示例 |
| --- | --- | --- |
| feat | 新功能 | `feat: add product list api` |
| fix | 修复问题 | `fix: correct order total amount calculation` |
| docs | 文档 | `docs: add system design document` |
| refactor | 重构 | `refactor: simplify cart service logic` |
| test | 测试 | `test: add order service tests` |
| chore | 构建或配置 | `chore: update mysql config` |

### 12.5 协作要求

- 每个成员从 `develop` 分支拉取自己的功能分支。
- 每个功能分支只开发对应模块，避免跨模块大范围修改。
- 合并前必须保证项目可以启动。
- 重要接口需要完成基本测试。
- 发生冲突时，由相关模块负责人和项目负责人共同处理。

## 13. 部署设计

### 13.1 本地开发环境

| 环境 | 配置 |
| --- | --- |
| JDK | 17 |
| Maven | 3.8+ |
| MySQL | 8.x |
| 后端端口 | 8080 |
| 数据库 | `ski_gear_mall` |

### 13.2 配置文件示例

```yaml
server:
  port: 8080

spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/ski_gear_mall?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: root
    password: root

mybatis:
  mapper-locations: classpath:mapper/*.xml
  type-aliases-package: com.skigear.mall.entity
```

### 13.3 启动流程

```text
1. 创建 MySQL 数据库 ski_gear_mall。
2. 执行 schema.sql 创建表。
3. 执行 data.sql 初始化分类、商品、管理员账号。
4. 修改 application.yml 数据库账号密码。
5. 执行 mvn spring-boot:run 启动后端服务。
6. 访问接口或前端页面进行功能测试。
```

## 14. 非功能需求

### 14.1 性能需求

- 商品列表接口支持分页查询。
- 高频查询字段添加索引，例如用户名、订单编号、分类 ID。
- 下单过程使用事务保证订单和库存一致。

### 14.2 可维护性需求

- Controller 不直接写复杂业务逻辑。
- Service 负责业务流程和事务。
- Mapper 只负责数据库访问。
- 通用响应、异常、常量统一管理。

### 14.3 可扩展性需求

后续可以扩展以下功能：

- 商品评价。
- 优惠券。
- 收藏夹。
- 真实支付接口。
- 物流单号管理。
- 数据统计后台。

## 15. 测试设计概述

详细测试内容将在《测试文档》中编写，本设计文档仅列出测试范围。

### 15.1 功能测试范围

- 注册登录测试。
- 商品列表和详情测试。
- 分类查询测试。
- 购物车增删改查测试。
- 下单和库存扣减测试。
- 订单状态流转测试。
- 管理员后台接口测试。

### 15.2 接口测试工具

- Postman
- Apifox
- JUnit
- Spring Boot Test

### 15.3 重点测试场景

- 用户重复注册。
- 登录密码错误。
- 库存不足时下单。
- 用户访问他人订单。
- 管理员修改商品状态。
- 订单取消后状态是否正确。

## 16. 风险与解决方案

| 风险 | 影响 | 解决方案 |
| --- | --- | --- |
| 分工不清导致代码冲突 | 影响开发进度 | 使用明确分支和模块边界 |
| 数据库表设计频繁变化 | 影响接口联调 | 先确认核心表结构，再开发 |
| 库存扣减不一致 | 影响订单正确性 | 下单流程加事务和库存校验 |
| 权限控制遗漏 | 造成越权访问 | 后台接口统一角色校验 |
| 文档与代码不一致 | 影响答辩和验收 | 每次功能完成后同步更新文档 |

## 17. 里程碑计划

| 阶段 | 时间建议 | 任务 |
| --- | --- | --- |
| 第 1 阶段 | 第 1 天 | 完成需求分析、设计文档、数据库设计 |
| 第 2 阶段 | 第 2-3 天 | 完成项目初始化、用户、商品、分类模块 |
| 第 3 阶段 | 第 4-5 天 | 完成购物车、订单、地址模块 |
| 第 4 阶段 | 第 6 天 | 完成后台管理、接口联调、基础页面 |
| 第 5 阶段 | 第 7 天 | 完成测试文档、原型文档、Git 协作记录和最终整理 |

## 18. 总结

滑雪装备商城系统采用 Spring Boot、MyBatis 和 MySQL 构建，整体架构清晰，模块划分明确，适合五人团队通过 Git 进行协作开发。系统围绕商城核心业务设计，包括用户、商品、分类、购物车、订单、地址和后台管理模块。后续开发应优先完成数据库脚本和 Spring Boot 基础工程，再按团队分工推进各业务模块，最后补齐产品原型、测试文档和 Git 协作过程记录。
