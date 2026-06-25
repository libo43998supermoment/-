# 实习任务管理系统 MVP

这是根据 `2026年浙江汇信科技-全栈开发实习笔试题.html` 完成的交付项目，包含 Spring Boot 后端、Vue3 + Vite 前端、数据库脚本和设计文档。

## 功能清单

- 用户登录/注册：默认账号 `mentor / 123456`、`intern / 123456`，使用 mock token。
- 任务 CRUD：创建、查看、编辑、删除任务。
- 状态流转：`TODO -> IN_PROGRESS -> DONE`。
- 任务筛选/搜索：支持关键词和状态筛选。
- 卡片/表格双视图：任务列表可切换看板卡片和表格。
- 任务关联资讯：每个任务可配置 `newsKeyword`，详情操作中按关键词拉取资讯。
- 实时资讯模块：后端读取 RSS，失败时返回本地 fallback，保证演示可用。
- 加分项：优先级颜色、仪表盘统计、截止日期字段、任务导出可按接口扩展。

## 技术栈

- 后端：Java 8 + Spring Boot 2.7.18 + Spring Data JPA + H2/MySQL
- 前端：Vue3 + Vite + Element Plus + Axios
- 数据库：默认 H2 内存库；`database/schema.sql` 可迁移到 MySQL

说明：题目推荐 Spring Boot 3.x，但当前机器只有 Java 8。Spring Boot 3.x 需要 Java 17，因此本项目选择兼容本机环境的 Spring Boot 2.7.x；若部署环境为 Java 17，可将 Boot 版本升级到 3.x。

## 启动方式

### 后端

```bash
cd backend
mvn spring-boot:run
```

后端地址：`http://localhost:8080`

H2 控制台：`http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:taskdb`
- User: `sa`
- Password: 留空

### 前端

```bash
cd frontend
npm install
npm run dev
```

前端地址：`http://127.0.0.1:5173`

## 主要接口

- `POST /api/auth/login` 登录
- `POST /api/auth/register` 注册
- `GET /api/users` 用户列表
- `GET /api/tasks` 任务列表，支持 `status`、`assigneeId`、`dueBefore`、`keyword`
- `POST /api/tasks` 新建任务
- `PUT /api/tasks/{id}` 编辑任务
- `PATCH /api/tasks/{id}/status` 状态流转
- `DELETE /api/tasks/{id}` 删除任务
- `GET /api/news?keyword=Spring Boot` 获取资讯
- `GET /api/dashboard` 获取统计

## AI 辅助说明

本项目使用 AI 辅助完成需求拆解、代码生成和文档整理。验证方式包括：

- 对照题目逐项检查功能覆盖。
- 保留简单 mock token，避免把演示项目复杂化为完整安全体系。
- 实时资讯模块提供 RSS 拉取和 fallback，避免网络不稳定导致核心流程不可演示。
- 数据模型、接口和前端字段保持一致，减少联调风险。

## 交付物

- 完整代码：`backend/`、`frontend/`
- 数据库脚本：`database/schema.sql`
- 设计文档：`docs/design.md`
