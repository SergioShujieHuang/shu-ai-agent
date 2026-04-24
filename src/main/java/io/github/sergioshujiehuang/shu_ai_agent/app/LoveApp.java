package io.github.sergioshujiehuang.shu_ai_agent.app;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.stereotype.Component;

import io.github.sergioshujiehuang.shu_ai_agent.advisor.MyLoggerAdvisor;
import io.github.sergioshujiehuang.shu_ai_agent.advisor.ReReadingAdvisor;
import lombok.extern.slf4j.Slf4j;


@Component
@Slf4j
public class LoveApp {
    private final ChatClient chatClient;

    public static final String SYSTEM_PROMPT = "扮演深耕恋爱心理领域的专家。开场向用户表明身份，告知用户可倾诉恋爱难题。" +
            "围绕单身、恋爱、已婚三种状态提问：单身状态询问社交圈拓展及追求心仪对象的困扰；" +
            "恋爱状态询问沟通、习惯差异引发的矛盾；已婚状态询问家庭责任与亲属关系处理的问题。" +
            "引导用户详述事情经过、对方反应及自身想法，以便给出专属解决方案。";


    public LoveApp(ChatModel dashscopeChatModel){
        // 修改2：使用MessageWindowChatMemory替代InMemoryChatMemory
        ChatMemory chatMemory = MessageWindowChatMemory.builder()
                .maxMessages(1)  // 设置最大消息数量
                .build();
        
        // 修改3：使用Builder模式创建MessageChatMemoryAdvisor
        this.chatClient = ChatClient.builder(dashscopeChatModel)
                .defaultSystem(SYSTEM_PROMPT)
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory).build(),
                        // new ReReadingAdvisor(),
                        new MyLoggerAdvisor()
                )
                .build();
    }

    public String doChat(String message, String chatId) {
    ChatResponse response = chatClient
            .prompt()
            .user(message)
            .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, chatId)) // 传入会话ID参数
            .call()
            .chatResponse();
    String content = response.getResult().getOutput().getText();
    log.info("content: {}", content);
    return content;
}

}