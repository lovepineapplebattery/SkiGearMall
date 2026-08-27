# SkiGearMall

滑雪装备商城系统，后端采用 Spring Boot + MyBatis + MySQL。

## 当前进度

- 已完成项目 Maven 工程初始化。
- 已完成统一响应、异常处理、JWT 登录认证和权限拦截。
- 已完成用户注册、登录、个人资料接口。
- 已完成商品查询、商品详情和管理员商品维护接口。
- 已完成分类查询和管理员分类维护接口。
- 已完成购物车、收货地址和订单主流程接口。
- 已完成 MySQL 建表脚本和初始化数据脚本。
- 已完成管理员订单/用户管理、购物车选中、默认地址、确认收货等补充流程。
- 已加入基础自动化测试和测试文档。
- 设计文档和页面原型位于 `docs/` 目录。

## 环境要求

- JDK 17
- Maven 3.8+
- MySQL 8.x

## 初始化数据库

使用 MySQL 客户端依次执行：

```sql
source src/main/resources/sql/schema.sql;
source src/main/resources/sql/data.sql;
```

如果使用 Windows 图形化工具，可以直接打开并执行这两个 SQL 文件。

## 修改数据库配置

打开 `src/main/resources/application.yml`，修改以下配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/ski_gear_mall
    username: root
    password: root
```

## 启动项目

```bash
mvn spring-boot:run
```

服务默认运行在 `http://localhost:8080`。

## 常用接口

| 方法 | 地址 | 说明 |
| --- | --- | --- |
| POST | `/api/user/register` | 用户注册 |
| POST | `/api/user/login` | 用户登录 |
| GET | `/api/categories` | 查询启用分类 |
| GET | `/api/products` | 分页查询商品 |
| GET | `/api/products/{id}` | 查询商品详情 |
| GET | `/api/cart` | 查询购物车 |
| POST | `/api/cart` | 加入购物车 |
| GET | `/api/addresses` | 查询收货地址 |
| POST | `/api/orders` | 创建订单 |
| GET | `/api/orders` | 查询我的订单 |
| POST | `/api/admin/login` | 管理员登录 |

登录后访问受保护接口时，在请求头中携带：

```text
Authorization: Bearer <token>
```

## 默认管理员

初始化脚本会创建管理员账号：

```text
用户名：admin
密码：admin123
```

生产环境部署前必须修改 JWT 密钥、数据库密码和管理员密码。

## 项目文档

- [系统设计文档](docs/design-document.md)
- [页面原型文档](docs/prototype-document.md)
- [Git 协作开发记录](docs/git-collaboration.md)
