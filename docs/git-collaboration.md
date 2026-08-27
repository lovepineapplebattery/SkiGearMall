# Git 五人协作开发记录

## 1. 远程仓库

```text
https://github.com/lovepineapplebattery/SkiGearMall.git
```

## 2. 团队角色

| 成员 | 分支 | 负责内容 |
| --- | --- | --- |
| 成员 A | `feature/common-framework` | Spring Boot 工程、公共响应、异常、JWT、跨域配置 |
| 成员 B | `feature/user-auth` | 用户注册、登录、个人中心、管理员登录 |
| 成员 C | `feature/product-category` | 商品查询、商品详情、商品管理、分类管理 |
| 成员 D | `feature/cart-order` | 购物车、收货地址、订单流程 |
| 成员 E | `feature/database-init`、`docs/project-documents` | 数据库脚本、设计文档、页面原型、项目说明 |

## 3. 分支结构

```text
main
└── develop
    ├── feature/common-framework
    ├── feature/user-auth
    ├── feature/product-category
    ├── feature/cart-order
    ├── feature/database-init
    └── docs/project-documents
```

## 4. 阶段性提交记录

| 阶段 | 提交 | 内容 | 结果 |
| --- | --- | --- | --- |
| 1 | `chore: initialize spring boot project framework` | 初始化 Maven 工程、公共基础设施和认证配置 | 已推送并合并到 `develop` |
| 2 | `feat: implement user authentication and profile` | 用户注册登录和个人资料 | 已推送并合并到 `develop` |
| 3 | `feat: implement product and category management` | 商品和分类业务 | 已推送并合并到 `develop` |
| 4 | `feat: implement cart address and order workflow` | 购物车、地址和订单 | 已推送并合并到 `develop` |
| 5 | `feat: add mysql schema and seed data` | MySQL 表结构、索引和初始化商品 | 已推送并合并到 `develop` |
| 6 | `docs: complete project documents and collaboration record` | 项目文档、原型和协作记录 | 已推送并合并到 `develop` |
| 7 | `feat: complete backend workflow and add tests` | 管理员订单/用户管理、订单状态补全、测试文档和自动化测试 | 本阶段完成后推送并合并 |

## 5. 标准协作流程

```bash
git switch develop
git pull origin develop
git switch -c feature/模块名称

git add .
git commit -m "feat: describe the completed feature"
git push -u origin feature/模块名称

# 通过 Pull Request 合并到 develop
git switch develop
git pull origin develop
git merge --no-ff feature/模块名称
git push origin develop
```

## 6. 当前集成结果

- 远程仓库已创建并推送 `develop` 分支。
- 各功能分支均保留，便于查看每位成员的开发成果。
- `develop` 作为集成分支，包含当前全部后端代码、数据库脚本和项目文档。
- 集成前执行 `mvn test`，当前项目编译和测试生命周期通过。
- 当前自动化测试共 3 项，覆盖 JWT 解析和商品服务核心校验。
- 最终验收后将 `develop` 合并到 `main`。
