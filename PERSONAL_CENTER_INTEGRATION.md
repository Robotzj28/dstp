# 个人中心模块与社区数据集成文档

## 1. 概述
本文档详细描述了个人中心（Personal Center）各模块与社区（Community）数据的集成方案。
涉及模块包括：我的关注、我的粉丝、我的文章、草稿箱、我的收藏、数据概览、粉丝分析。
集成目标是将前端 Mock 数据替换为真实的后端 API 数据，并保留原有的前端交互体验（筛选、排序、UI 效果）。

## 2. 后端 API 接口

### 2.1 个人中心控制器 (`PersonalCenterController`)
位于 `com.ruoyi.web.controller.system.PersonalCenterController`

| 接口路径 | 方法 | 描述 | 参数 |
| :--- | :--- | :--- | :--- |
| `/api/personal/profile` | GET | 获取个人资料 | - |
| `/api/personal/statistics` | GET | 获取数据概览统计 | `timeRange` (all, 7d, 30d, 90d, 1y) |
| `/api/personal/fans-analysis` | GET | 获取粉丝分析数据 | - |
| `/api/personal/following` | GET | 获取我的关注列表 | `keyword`, `filterType`, `sortBy`, `sortOrder`, `pageNum`, `pageSize` |
| `/api/personal/followers` | GET | 获取我的粉丝列表 | `keyword`, `filterType`, `sortBy`, `sortOrder`, `pageNum`, `pageSize` |
| `/api/personal/follow` | POST | 关注用户 | `userId` |
| `/api/personal/unfollow` | DELETE | 取消关注 | `userId` |
| `/api/personal/remove-follower` | DELETE | 移除粉丝 | `userId` |
| `/api/personal/groups` | GET/POST/DEL | 用户分组管理 | - |

### 2.2 社区文章控制器 (`CommunityArticleController`)
位于 `com.ruoyi.web.controller.creation.CommunityArticleController`

| 接口路径 | 方法 | 描述 | 参数 |
| :--- | :--- | :--- | :--- |
| `/community/articles/my-list` | GET | 获取我的文章列表 | `status`, `keyword`, `categoryId`, `sortBy`, `pageNum`, `pageSize` |
| `/community/articles/my-drafts` | GET | 获取草稿箱列表 | `keyword`, `sortBy`, `pageNum`, `pageSize` |
| `/community/articles/my-collections` | GET | 获取我的收藏列表 | `keyword`, `categoryId`, `sortBy`, `pageNum`, `pageSize` |
| `/community/articles/{id}` | DELETE | 删除文章（逻辑删除） | `id` |

## 3. 前端组件集成

### 3.1 API 封装
- `src/api/personal.ts`: 封装了个人中心相关的所有 API，包括统计、粉丝分析、社交关系管理等。
- `src/api/community.ts`: 封装了文章相关的 API，新增了 `getMyArticles`, `getMyDrafts`, `getMyCollections`, `deleteArticle` 等方法。

### 3.2 组件修改详情

#### (1) 我的文章 (`MyArticles.vue`)
- **数据源**: 替换 mock 数据为 `getMyArticles` API 调用。
- **筛选/排序**: 将前端筛选改为后端筛选，参数映射：
  - `status`: 映射到后端 `status` 字段 (1: 已发布, 0: 草稿)。
  - `sortType`: 映射到后端 `sortBy` 字段 (newest -> createTime, popular -> viewCount, comments -> commentCount)。
- **删除功能**: 集成 `deleteArticle` API，支持逻辑删除，删除成功后刷新列表。

#### (2) 草稿箱 (`MyDrafts.vue`)
- **数据源**: 替换 mock 数据为 `getMyDrafts` API 调用。
- **筛选/排序**: 支持按关键词搜索和按时间/热度排序。
- **操作**: 支持编辑（跳转到编辑器）和删除。

#### (3) 我的收藏 (`MyCollections.vue`)
- **数据源**: 替换 mock 数据为 `getMyCollections` API 调用。
- **筛选/排序**: 支持按分类筛选和关键词搜索。
- **操作**: 支持取消收藏和查看详情。

#### (4) 我的关注 (`FollowingList.vue`)
- **数据源**: 替换 mock 数据为 `getFollowing` API 调用。
- **分组管理**: 集成了用户分组管理功能，支持将关注用户添加到不同分组。
- **操作**: 支持取消关注和私信（预留入口）。

#### (5) 我的粉丝 (`FollowersList.vue`)
- **数据源**: 替换 mock 数据为 `getFollowers` API 调用。
- **数据展示**: 显示粉丝的基础信息及互动数据（共同关注、互动次数等）。
- **操作**: 支持回粉、移除粉丝和私信（预留入口）。

#### (6) 数据概览 (`DataAnalytics.vue`)
- **数据源**: 替换 mock 数据为 `getPersonalStatistics` API 调用。
- **图表**: 使用 ECharts 展示浏览量趋势、互动数据等，数据由后端动态计算返回。
- **核心指标**: 展示总浏览量、获赞数、评论数、粉丝数及其增长趋势；其中总量字段由后端聚合用户已发布文章数据实时计算（`viewsCount`, `likesCount`, `commentsCount`, `collectionsCount`, `articlesCount`）。

#### (7) 粉丝分析 (`FansAnalytics.vue`)
- **数据源**: 替换 mock 数据为 `getFansAnalysis` API 调用。
- **图表**:
  - **增长趋势**: 展示新增粉丝和流失粉丝曲线。
  - **年龄分布**: 使用性别分布作为代理维度，后端返回百分比值及配色，饼图展示。
  - **活跃时段**: 展示粉丝活跃时间分布折线图。
  - **地区分布**: 展示粉丝地域分布 Top 10，包含数量与占比（`count`, `percentage`）。
- **质量评估**: 基于互动率和活跃度计算粉丝质量等级（优质、活跃、普通、潜水）。

### 3.3 响应数据结构要点
- `GET /api/personal/statistics` 返回字段：`currentStats`, `growthStats`, `trendData`。其中 `currentStats` 的浏览量、点赞、评论、收藏、文章总数由文章聚合实时计算注入。
- `GET /api/personal/fans-analysis` 返回字段：`totalFans`, `newFansThisPeriod`, `activeRate`, `interactionRate`, `retentionRate`, `growthData`（`week`, `month` 两个维度，含 `dates`, `newFans`, `lostFans`），`ageData`（百分比与颜色），`regionData`（`name`, `count`, `percentage`），`activityData`（24 小时归一化 0..1），`qualityStats`，`interestTags`。

## 4. 关键技术点

### 4.1 逻辑删除
文章删除采用逻辑删除模式 (`del_flag = '2'`)，而非物理删除，保证数据可追溯。后端接口增加了权限校验，仅允许作者本人或管理员执行删除操作。

### 4.2 权限控制
- 鉴权策略：除明确放行的少量接口外（如 `/api/personal/wechat/userinfo`, `/api/personal/wechat/access-token`, `/api/personal/infoByopenId`, `/api/personal/register`, `/api/personal/send`, `/login-phone`，以及部分社区公开接口如 `/api/community/stats/**`, `/api/community/qa/**`），其余请求均需认证。
- 认证方式：支持 JWT 与 API Key 两种方式。
  - JWT：前端登录后通过 `Authorization: Bearer <token>` 携带；由 `JwtAuthenticationTokenFilter` 验证并注入 `LoginUser`。
  - API Key：通过请求头 `X-API-Key: <id.secret>` 携带；`ApiKeyAuthenticationFilter` 在 JWT 之前运行，校验通过后同样注入 `LoginUser`。当前实现仅进行明文/BCrypt匹配，不校验状态、有效期、IP白名单、scope、限流等，生产需补齐策略。
- 个人中心数据接口（例如 `/api/personal/statistics`, `/api/personal/fans-analysis`, `/api/personal/following`, `/api/personal/followers`）均要求已认证。接口内部统一通过 `SecurityUtils.getUserId()` 获取当前用户，保证数据隔离。
- 业务权限：敏感操作具备所有权/角色校验，例如文章删除仅作者本人或管理员可执行（逻辑删除）。如需基于菜单权限控制，可结合 `@PreAuthorize("@ss.hasPermi('xxx')")` 与 `SysPermissionService` 使用。

### 4.3 数据一致性
前端筛选和排序逻辑全部下沉至后端数据库查询（MyBatis PageHelper），确保分页数据的一致性和准确性，避免前端分页造成的全量数据加载性能问题。

### 4.4 扩展性
- **粉丝分析**: 后端预留了基于 Redis 的实时分析接口扩展能力。
- **分组管理**: 设计了灵活的分组表结构，支持多对多关系。

### 4.5 后端数据聚合方法
- `CommunityArticleMapper.selectUserTotalStats(userId)`: 聚合该用户已发布文章的 `views`, `likes`, `comments`, `collections` 总和及 `totalArticles`，过滤逻辑删除与未发布状态。
- `UserFollowsMapper.selectFollowerGrowthStats(userId)`: 按日统计最近 30 天的新增粉丝数，返回 `date`, `count` 列表。

## 5. 待办事项 / 后续优化
1. **私信功能**: 目前仅预留了 UI 入口，后端 WebSocket 消息服务尚未集成。
2. **用户备注**: 关注列表中的用户备注功能需配合后端字段扩展。
3. **黑名单**: 需补充黑名单管理相关接口。
