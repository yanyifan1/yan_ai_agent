# 技术知识库智能助手（tech-kb-agent）

基于 **Spring AI** 构建的 AI 智能体应用，包含两部分能力：

1. **技术知识库问答应用**：面向后端开发者，支持多轮对话、基于自定义知识库的 RAG 检索问答、工具调用与 MCP 服务调用。
2. **自主规划智能体 SmartAgent**：基于 ReAct 模式，可自主推理并调用工具完成复合任务（联网搜索、网页抓取、资源下载、文件操作、终端操作、PDF 生成）。

## 技术栈

- Java 21 + Spring Boot 3
- Spring AI / LangChain4j
- RAG 知识库 + PgVector 向量数据库
- Tool Calling 工具调用、MCP 模型上下文协议
- ReAct Agent 智能体构建
- SSE 流式响应，前端 Vue3
- 工具库：Kryo 序列化 + Jsoup 网页抓取 + iText PDF 生成 + Knife4j 接口文档

## 模块结构

```
src/main/java/com/yan/agent/
  ├─ agent/        智能体框架（BaseAgent → ReActAgent → ToolCallAgent → SmartAgent）
  ├─ app/          知识库问答应用 KnowledgeApp
  ├─ rag/          RAG 链路（文档加载 / 切分 / 元信息增强 / 向量存储 / 检索增强 / 查询重写）
  ├─ tools/        7 个可供模型调用的工具
  ├─ advisor/      自定义 Advisor（日志、Re2 推理增强）
  └─ chatmemory/   对话记忆持久化
image-search-mcp-server/   图片搜索 MCP 服务（支持 SSE / stdio 双传输模式）
tech-kb-frontend/          Vue3 前端（对话界面 + 智能体执行过程流式展示）
```

## 快速开始

```bash
# 1. 配置大模型 API Key（支持 DashScope 云端或 Ollama 本地）
#    见 src/main/resources/application.yml

# 2. 启动后端
./mvnw spring-boot:run

# 3. 启动前端
cd tech-kb-frontend && npm install && npm run dev
```

接口文档：启动后访问 `http://localhost:8123/api/swagger-ui.html`
