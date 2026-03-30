package com.codespace.EasyBasket;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
@Configuration //to make class as a bean producer
public class AppConfig {
    @Value("${EasyBasket.aiModel}")
    private String model;
    @Bean
    public AiService gemini(){
        return new GeminiService();
    }
    @Bean
    public AiService chatgpt(){
        return new ChatGPTService();
    }
    @Bean
    @Scope("prototype")
    public ResponseGenerator responseGenerator(){
        if(model.equals("chatgpt"))
            return new ResponseGenerator(new ChatGPTService());
    return new ResponseGenerator(new GeminiService());
    }
}