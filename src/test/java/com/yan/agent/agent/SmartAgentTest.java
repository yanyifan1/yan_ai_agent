package com.yan.agent.agent;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SmartAgentTest {

    @Resource
    private SmartAgent smartAgent;

    @Test
    public void run() {
        String userPrompt = """
                请帮我查找 Spring AI 中 RAG 检索增强能力的官方文档，
                并结合网络资料，整理一份 MCP 协议接入的实践步骤，
                并以 PDF 格式输出""";
        String answer = smartAgent.run(userPrompt);
        Assertions.assertNotNull(answer);
    }
}