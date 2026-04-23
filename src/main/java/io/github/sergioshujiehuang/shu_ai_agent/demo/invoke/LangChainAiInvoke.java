// package io.github.sergioshujiehuang.shu_ai_agent.demo.invoke;

// import org.springframework.boot.CommandLineRunner;
// import org.springframework.stereotype.Component;
// import dev.langchain4j.model.chat.ChatLanguageModel;
// import dev.langchain4j.community.model.dashscope.QwenChatModel;

// @Component
// public class LangChainAiInvoke implements CommandLineRunner {

//     @Override
//     public void run(String... args) {
//         ChatLanguageModel qwenModel = QwenChatModel.builder()
//                 .apiKey(TestAPIKey.API_KEY)
//                 .modelName("qwen-max")
//                 .build();

//         String answer = qwenModel.chat("I am Shu");
//         System.out.println(answer);
//     }
// }