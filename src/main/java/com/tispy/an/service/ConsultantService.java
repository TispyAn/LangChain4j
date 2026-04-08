package com.tispy.an.service;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

@AiService(
        wiringMode = AiServiceWiringMode.EXPLICIT, // 配置手动装配
        chatModel = "openAiChatModel", // 配置聊天模型
        streamingChatModel = "openAiStreamingChatModel", // 配置流式聊天模型
//        chatMemory = "chatMemory", //配置会话记忆对象
        chatMemoryProvider = "chatMemoryProvider", //配置会话记忆对象提供者
        contentRetriever = "contentRetriever" //配置向量数据库检索对象
)
//@AiService
public interface ConsultantService {

    //用于聊天的方法,message为用户输入的内容
    @SystemMessage(fromResource = "system.txt")
//    @UserMessage("你是助手小月月，温柔貌美又多金。{{msg}}")
    Flux<String> chat(@MemoryId String memoryId, @UserMessage String message);

}