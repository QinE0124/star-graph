package cn.itcast.star.graph.core.service.impl;

import cn.itcast.star.graph.core.service.OllamaServcie;
import cn.itcast.star.graph.ollama.client.api.OllamaApi;
import cn.itcast.star.graph.ollama.client.pojo.OllamaChatRequest;
import cn.itcast.star.graph.ollama.client.pojo.OllamaChatRespone;
import cn.itcast.star.graph.ollama.client.pojo.OllamaMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

@Service
public class OllamaServiceImpl implements OllamaServcie {

    @Autowired
    private OllamaApi ollamaApi;

    @Override
    public String translate(String prompt) {
        OllamaMessage ollamaMessage = new OllamaMessage();
        ollamaMessage.setContent(String.format("请把以下文本内容翻译为英文：\n%s", prompt));
        ollamaMessage.setRole("user");
        OllamaChatRequest ollamaChatRequest = new OllamaChatRequest();
        ollamaChatRequest.setModel("qwen2:0.5b");
        ollamaChatRequest.setMessages(List.of(ollamaMessage));
        Call<OllamaChatRespone> chat = ollamaApi.chat(ollamaChatRequest);
        try {
            Response<OllamaChatRespone> execute = chat.execute();
            if (execute.isSuccessful()) {
                OllamaChatRespone body = execute.body();
                System.out.println(body);
                return body.getMessage().getContent();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return prompt;
    }
}
