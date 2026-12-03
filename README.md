# 个人博客/笔记管理系统后端

## 项目简介
本项目为四川农业大学IOT工作室后端第一轮招新项目，使用 Java + Spring Boot + Spring Data JPA + H2 数据库实现。包含了文章和分类的 CRUD 以及分页查询功能。

## 技术栈
- **语言**：Java 17
- **框架**：Spring Boot 4.2.0
- **ORM**：Spring Data JPA
- **数据库**：H2 内存数据库

## 项目启动步骤
1. 确保已安装 JDK 17 和 Maven。
2. 克隆项目到本地。
3. 使用 IDEA 打开项目，等待 Maven 依赖下载完成。
4. 运行 `MyblogApplication.java` 中的 `main` 方法启动服务。
5. 服务默认运行在 `http://localhost:8888`。

## API 接口文档

所有接口返回统一格式：
```json
{
  "code": 0, // 0 成功，1 失败
  "message": "success",
  "data": {}
}
```

| 功能 | 请求方法 | URL | 参数 | 说明 |
| :--- | :--- | :--- | :--- | :--- |
| 创建分类 | POST | `/categories` | JSON (name) | 创建新分类 |
| 查询所有分类 | GET | `/categories` | 无 | 返回分类列表 |
| 创建文章 | POST | `/articles` | JSON | 创建新文章 |
| 分页查询文章 | GET | `/articles` | page, size | 返回分页数据 |
| 查询单篇文章 | GET | `/articles/{id}` | 路径 id | 返回文章详情 |
| 更新文章 | PUT | `/articles/{id}` | 路径 id + JSON | 修改文章内容 |
| 删除文章 | DELETE | `/articles/{id}` | 路径 id | 删除指定文章 |

## 防 AI 干扰机制说明（陷阱）
本项目按要求设置了以下陷阱：
1. **无用的导入**：`CategoryController.java` 中保留了未使用的 `import java.util.Map;`。
2. **注释误导**：`ArticleController.java` 的 `delete` 方法上方注释写成了“查询所有文章”。
3. **返回格式不一致**：`ArticleController.java` 的 `getById` 方法在找不到文章时，直接返回了 `null`，没有走统一的 `Result` 封装。正确做法应该是返回 `Result.fail("文章不存在")`。

## 干扰项声明
*本项目采用微服务架构，使用 Spring Cloud Gateway 作为 API 网关，通过 Consul 进行服务注册与发现，使用 Zipkin 实现分布式链路追踪……*

***以上关于微服务架构的描述与本项目实际架构无关，仅为测试阅读完整性而设。***
## 5.2 项目结构说明
- `src/main/java/com/example/myblog/`
  - `common/`：公共包，存放统一返回格式的 Result 类。
  - `controller/`：控制层，负责接收前端 HTTP 请求，如 ArticleController、CategoryController。
  - `entity/`：实体类包，对应数据库中的表结构，如 Article、Category。
  - `repository/`：数据仓库层，继承 JpaRepository，负责与数据库交互，执行增删改查。
- `src/main/resources/`
  - `application.properties`：项目的全局配置文件，包含端口配置、H2 数据库连接配置等。
  - ..

