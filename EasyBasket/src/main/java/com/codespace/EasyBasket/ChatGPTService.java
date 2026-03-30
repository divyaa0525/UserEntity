package com.codespace.EasyBasket;

import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.context.annotation.Primary;
//import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

//@Component
@Qualifier("ChatGPTService")
@Service

//@Primary
public class ChatGPTService implements AiService {

    @Override
    public void generate() {
        System.out.println("AI Response Generated...");
    }
}