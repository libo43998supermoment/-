# 实习任务管理系统设计文档

## 1. 系统架构

```mermaid
flowchart LR
  User["用户浏览器"] --> Vue["Vue3 + Vite 前端"]
  Vue --> API["Spring Boot REST API"]
  API --> DB["H2/MySQL 数据库"]
  API --> RSS["外部 RSS/API 资讯源"]
```

前后端分离。前端负责登录、任务看板、表格视图、编辑弹窗、资讯展示；后端负责认证 mock、任务 CRUD、筛选查询、状态流转、用户数据和资讯聚合。

## 2. 数据库表设计

### users

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| id | BIGINT | 主键 |
| username | VARCHAR(64) | 登录名，唯一 |
| password | VARCHAR(128) | 演示密码 |
| display_name | VARCHAR(128) | 展示名 |
| role | VARCHAR(32) | `MENTOR` / `INTERN` |

### tasks

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| id | BIGINT | 主键 |
| title | VARCHAR(255) | 任务标题 |
| description | TEXT | 任务描述 |
| status | VARCHAR(32) | `TODO` / `IN_PROGRESS` / `DONE` |
| priority | VARCHAR(32) | `HIGH` / `MEDIUM` / `LOW` |
| assignee_id | BIGINT | 负责人 |
| mentor_id | BIGINT | 导师 |
| due_date | DATE | 截止日期 |
| news_keyword | VARCHAR(128) | 关联资讯关键词 |
| created_at | DATETIME | 创建时间 |
| updated_at | DATETIME | 更新时间 |

## 3. API 设计

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| POST | `/api/auth/login` | 登录并返回 mock token |
| POST | `/api/auth/register` | 注册实习生账号 |
| GET | `/api/users` | 用户列表 |
| GET | `/api/tasks` | 任务列表和筛选 |
| POST | `/api/tasks` | 创建任务 |
| PUT | `/api/tasks/{id}` | 更新任务 |
| PATCH | `/api/tasks/{id}/status` | 更新状态 |
| DELETE | `/api/tasks/{id}` | 删除任务 |
| GET | `/api/news` | 根据关键词获取资讯 |
| GET | `/api/dashboard` | 任务统计 |

## 4. 技术选型理由

- Spring Boot：适合快速构建 RESTful API，配合 JPA 能快速完成 CRUD。
- H2：便于本地演示，无需提前安装 MySQL；脚本兼容 MySQL 迁移。
- Vue3 + Vite：启动快，Composition API 适合拆分任务看板、编辑弹窗、资讯组件。
- Element Plus：快速提供表格、表单、弹窗、标签等后台系统常见组件。

## 5. AI 使用心得

AI 主要用于需求拆解、模块划分、样板代码生成和文档补齐。使用过程中需要人工把控：

- 技术版本必须匹配本机 Java 8，不能盲目使用 Spring Boot 3.x。
- 资讯 API 可能受网络影响，因此增加 fallback，保证 MVP 可演示。
- 生成代码后按接口字段逐项核对，避免前后端字段不一致。

## 6. 遇到的问题与解决思路

- 原始 HTML 出现编码乱码：通过上下文识别出题目要求，再按交付物逐项实现。
- 本机缺少 Maven：项目仍按标准 Maven 结构交付，后续安装 Maven 后可直接运行。
- 外部 RSS 不稳定：后端捕获异常并返回 fallback 数据，不影响任务关联资讯功能展示。
