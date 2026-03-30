package com.codespace.EasyBasket;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
//import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import java.util.List;
//@Component
@Primary

@Service
public class GeminiService implements AiService{
    @Value("${EasyBasket.country}")
    private String country;
    @Value("${EasyBasket.isActive}")
    private boolean isActive;
    @Value("${EasyBasket.listOfValues}")
    private List<String>values;

    public GeminiService(){
        System.out.println("Gemini bean created");
    }

    public void generate(){
        
        System.out.println("This is Gemini response");
        System.out.println("Easybasket's country: "+country);
        //System.out.println("Easybasket's isActive: "+isActive);
    }
}
