package com.yan.agent.app;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

@SpringBootTest
class KnowledgeAppTest {

    @Resource
    private KnowledgeApp knowledgeApp;

    @Test
    void testChat() {
        String chatId = UUID.randomUUID().toString();
        // 第一轮
        String message = "你好，我是程序员鱼皮";
        String answer = knowledgeApp.doChat(message, chatId);
        // 第二轮
        message = "我想让另一半（编程导航）更爱我";
        answer = knowledgeApp.doChat(message, chatId);
        Assertions.assertNotNull(answer);
        // 第三轮
        message = "我的另一半叫什么来着？刚跟你说过，帮我回忆一下";
        answer = knowledgeApp.doChat(message, chatId);
        Assertions.assertNotNull(answer);
    }

    @Test
    void doChatWithReport() {
        String chatId = UUID.randomUUID().toString();
        String message = "你好，我是程序员鱼皮，我想让另一半（编程导航）更爱我，但我不知道该怎么做";
        KnowledgeApp.KnowledgeReport knowledgeReport = knowledgeApp.doChatWithReport(message, chatId);
        Assertions.assertNotNull(knowledgeReport);
    }

    @Test
    void doChatWithRag() {
        String chatId = UUID.randomUUID().toString();
        String message = "我已经结婚了，但是婚后关系不太亲密，怎么办？";
        String answer = knowledgeApp.doChatWithRag(message, chatId);
        Assertions.assertNotNull(answer);
    }

    @Test
    void doChatWithTools() {
        // 测试联网搜索问题的答案
        testMessage("MySQL 的 InnoDB 为什么用 B+ 树而不是 B 树？");

        // 测试网页抓取：抓取技术文档
        testMessage("最近和对象吵架了，看看编程导航网站（codefather.cn）的其他情侣是怎么解决矛盾的？");

        // 测试资源下载：图片下载
        testMessage("直接下载一张适合做手机壁纸的星空情侣图片为文件");

        // 测试终端操作：执行代码
        testMessage("执行 Python3 脚本来生成数据分析报告");

        // 测试文件操作：保存用户档案
        testMessage("保存我的技术笔记为文件");

        // 测试 PDF 生成
        testMessage("生成一份‘MCP 协议接入指南’PDF，包含协议说明、接入步骤和示例代码");
    }

    private void testMessage(String message) {
        String chatId = UUID.randomUUID().toString();
        String answer = knowledgeApp.doChatWithTools(message, chatId);
        Assertions.assertNotNull(answer);
    }

    @Test
    void doChatWithMcp() {
        String chatId = UUID.randomUUID().toString();
        // 测试地图 MCP
//        String message = "请帮我查找 Spring AI 中 RAG 检索增强的官方文档";
//        String answer =  knowledgeApp.doChatWithMcp(message, chatId);
//        Assertions.assertNotNull(answer);
        // 测试图片搜索 MCP
        String message = "帮我搜索一些哄另一半开心的图片";
        String answer =  knowledgeApp.doChatWithMcp(message, chatId);
        Assertions.assertNotNull(answer);
    }
}
