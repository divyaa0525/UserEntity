package com.codespace.EasyBasket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.stereotype.Component;
//@Component
public class ResponseGenerator {
    private AiService aiModel;
    @Autowired
    public ResponseGenerator(@Qualifier("chatgptModel") AiService ai) {
        this.aiModel = ai;
    }
   /* public void generateResponse() {
        aiModel.generate();
    } */ 
   public ResponseGenerator(AiService ai,int a){
    
   }
   public void work(){
    //ChatGPTService model= new ChatGPTService();
    //model.generate();
    aiModel.generate();
   }
}