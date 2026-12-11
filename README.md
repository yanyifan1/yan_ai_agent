# Yan AI Agent · 技术知识库智能助手

基于 **Spring AI** 构建的 AI 智能体应用，包含两条主线：

1. **技术知识库问答**：面向后端开发者，支持多轮对话、基于自定义知识库的 RAG 检索问答、工具调用与 MCP 服务调用，回答 MySQL、Redis、Java 并发等技术问题。
2. **自主规划智能体 SmartAgent**：基于 ReAct 模式，能自行推理并组合调用工具完成复合任务（联网搜索、网页抓取、资源下载、文件操作、终端操作、PDF 生成）。

---

## 一、功能特性

- **知识库 RAG 问答**：文档加载 → 文本切分 → 元信息增强 → 向量存储 → 检索增强 → 查询改写，完整检索增强链路。
- **多轮对话记忆**：基于文件的对话记忆持久化（Kryo 序列化），保留上下文。
- **工具调用（Tool Calling）**：内置 7 个可供模型自主调用的工具（文件读写、联网搜索、网页抓取、资源下载、终端命令、PDF 生成、终止）。
- **MCP 服务集成**：通过 MCP 协议接入外部能力（高德地图、图片搜索服务），支持 SSE / stdio 两种传输模式。
- **ReAct 智能体**：`BaseAgent → ReActAgent → ToolCallAgent → SmartAgent` 分层框架，最多 20 步自主规划。
- **流式响应**：SSE 实时推送思考与执行过程，前端同步展示智能体运行轨迹。
- **推理增强**：自定义 Advisor（日志记录、Re2 再读推理）。

---

## 二、技术栈

| 层 | 技术 |
|---|---|
| 后端 | Java 21、Spring Boot 3.4、Spring AI 1.0、Spring AI Alibaba、LangChain4j |
| 模型 | 阿里云百炼 DashScope（qwen-plus）、Ollama 本地模型（gemma3:1b） |
| 向量库 | PostgreSQL + PgVector（HNSW 索引） |
| 智能体 | ReAct 模式、Tool Calling、MCP（SSE / stdio） |
| 工具库 | Kryo、Jsoup、iText PDF、Hutool、Knife4j |
| 前端 | Vue 3、Vue Router、Axios、SSE、Vite |

---

## 三、模块结构

```
.
├── src/main/java/com/yan/agent/
│   ├── agent/          智能体框架：BaseAgent → ReActAgent → ToolCallAgent → SmartAgent
│   ├── app/            知识库问答应用 KnowledgeApp
│   ├── rag/            RAG 链路：文档加载 / 切分 / 元信息增强 / 向量存储 / 检索增强 / 查询改写
│   ├── tools/          7 个可调用工具 + 统一注册
│   ├── advisor/        自定义 Advisor（日志、Re2 推理增强）
│   ├── chatmemory/     对话记忆持久化
│   ├── controller/     问答与智能体接口
│   └── config/         跨域等配置
├── src/main/resources/
│   ├── document/       内置后端技术知识库 Markdown 文档
│   ├── mcp-servers.json MCP 服务配置
│   └── application*.yml 配置
├── image-search-mcp-server/   图片搜索 MCP 服务（SSE / stdio 双模式）
└── tech-kb-frontend/          Vue 3 前端（对话界面 + 智能体执行过程流式展示）
```

内置工具一览：

| 工具 | 能力 |
|---|---|
| 文件操作 | 读取 / 写入文件 |
| 联网搜索 | 通过搜索引擎检索信息 |
| 网页抓取 | 解析网页正文 |
| 资源下载 | 按 URL 下载并保存资源 |
| 终端操作 | 执行命令 |
| PDF 生成 | 根据内容生成 PDF 文件 |
| 终止 | 结束智能体执行循环 |

---

## 四、本地运行

### 环境要求

- JDK 21+
- Node.js 16+、npm 7+
- （可选）PostgreSQL + PgVector 扩展，用于知识库向量存储
- （可选）Ollama，用于本地模型

### 1. 配置

在 `src/main/resources/application.yml` 中配置模型与密钥：

- 云端模型：填写 DashScope 的 API Key（占位符 `your-api-key` 需替换）。
- 搜索工具：填写搜索服务的 API Key。
- 向量库：按需启用 PgVector 数据源配置（配置块默认注释，取消注释并填入实际连接信息）。
- MCP：在 `src/main/resources/mcp-servers.json` 中按需启用地图 / 图片搜索服务，并填写相应 Key。

> 配置文件中仅保留占位符，请勿在仓库中提交真实密钥。

### 2. 启动后端

```bash
./mvnw spring-boot:run
```

服务默认端口 **8123**，上下文路径 `/api`。启动后可访问接口文档与健康检查页。

### 3. 启动前端

```bash
cd tech-kb-frontend
npm install
npm run dev
```

前端通过 SSE 与后端交互，实时展示知识库问答和智能体的执行过程。

### 4.（可选）启动 MCP 图片搜索服务

```bash
cd image-search-mcp-server
./mvnw clean package
```

打包后的 jar 由 `mcp-servers.json` 以 stdio 方式自动拉起；如需 SSE 模式，可单独启动该服务并在配置中切换传输方式。

---

## 五、知识库使用

内置三份后端技术文档（`src/main/resources/document/` 下，基础篇 / 进阶篇 / 实战篇）。首次运行时由 `KnowledgeDocumentLoader` 加载、切分并写入向量库；之后问答通过 RetrievalAugmentation Advisor 检索相关片段增强回答。要接入自己的文档，将 Markdown 放入该目录并调整加载配置即可。
