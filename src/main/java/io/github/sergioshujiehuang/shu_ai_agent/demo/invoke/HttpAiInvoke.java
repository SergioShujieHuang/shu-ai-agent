// package io.github.sergioshujiehuang.shu_ai_agent.demo.invoke;

// import cn.hutool.http.HttpRequest;
// import cn.hutool.http.HttpResponse;

// import java.util.HashMap;
// import java.util.Map;

// import cn.hutool.json.JSONObject;


// public class HttpAiInvoke {
//     public static void main(String[] args) {
//         // 替换为你的实际 API 密钥
//         String url = "https://dashscope.aliyuncs.com/api/v1/services/aigc/text-generation/generation";

//         // 设置请求头
//         Map<String, String> headers = new HashMap<>();
//         headers.put("Authorization", "Bearer " + TestAPIKey.API_KEY);
//         headers.put("Content-Type", "application/json");

//         // 设置请求体
//         JSONObject requestBody = new JSONObject();
//         requestBody.set("model", "qwen-plus");

//         JSONObject inset = new JSONObject();
//         JSONObject[] messages = new JSONObject[2];

//         JSONObject systemMessage = new JSONObject();
//         systemMessage.set("role", "system");
//         systemMessage.set("content", "You are a helpful assistant.");
//         messages[0] = systemMessage;

//         JSONObject userMessage = new JSONObject();
//         userMessage.set("role", "user");
//         userMessage.set("content", "你是谁？");
//         messages[1] = userMessage;

//         inset.set("messages", messages);
//         requestBody.set("input", inset);

//         JSONObject parameters = new JSONObject();
//         parameters.set("result_format", "message");
//         requestBody.set("parameters", parameters);

//         // 发送请求
//         HttpResponse response = HttpRequest.post(url)
//                 .addHeaders(headers)
//                 .body(requestBody.toString())
//                 .execute();

//         // 处理响应
//         if (response.isOk()) {
//             System.out.println("请求成功，响应内容：");
//             System.out.println(response.body());
//         } else {
//             System.out.println("请求失败，状态码：" + response.getStatus());
//             System.out.println("响应内容：" + response.body());
//         }
//     }
// }

