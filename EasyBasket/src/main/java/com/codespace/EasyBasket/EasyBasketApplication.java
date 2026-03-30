package com.codespace.EasyBasket;

//import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class EasyBasketApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(EasyBasketApplication.class, args);

        /*ResponseGenerator rg = context.getBean( ResponseGenerator.class);
        ResponseGenerator rg2 = context.getBean( ResponseGenerator.class);
        //generator.generateResponse();
		//ResponseGenerator rg=new ResponseGenerator(new GeminiService());
		rg.work(); */
       //ClaudeService cluade= context.getBean(ClaudeService.class);
        //ClaudeService cluade2= context.getBean(ClaudeService.class);
        //context.close();
    }
}