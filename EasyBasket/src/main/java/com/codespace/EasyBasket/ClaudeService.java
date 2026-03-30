package com.codespace.EasyBasket;

import org.springframework.context.annotation.Lazy;
//import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
@Lazy
@Component
//@Scope("prototype")
public class ClaudeService {
    public ClaudeService(){
        System.out.println("Claude is created");
    }
    @PostConstruct
    public void initiate(){
        System.out.println("Claude PostConstruct");
    }
    @PreDestroy
    public void destroy(){
        System.out.println("Claude Predestroy");
    }
}