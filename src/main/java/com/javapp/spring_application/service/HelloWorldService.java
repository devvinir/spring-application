package com.javapp.spring_application.service;


import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {
    
    
    public String helloService(String name){
        return "Hello World " + name;
    }

    
}