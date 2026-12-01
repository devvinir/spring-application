package com.javapp.spring_application.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
/* 
Esse é um controlador REST que lida com solicitações HTTP e retorna respostas JSON ou outros formatos de dados
 - Combina as anotações de @Controller e @ResponseBody, simplificando a criação de APIs RESTful no Spring Boot
 - @Controller: Indica que a classe é um controlador Spring MVC, responsável por lidar com solicitações 
    HTTP e retornar respostas
 - @ResponseBody: Indica que o valor retornado pelos métodos do controlador deve ser serial
*/
@RequestMapping("/hello-world")
// Define o caminho base para todas as solicitações mapeadas neste controlador. 
// Neste caso, todas as solicitações que começam com "/hello-world" serão tratadas por este controlador.
public class HelloWorldController {
    @GetMapping 
    // Responde as requisições Get no endpoint "/hello-world"
    public String hello(){
        try{  
            return "Hello World";
        } catch(RuntimeExeption e){
            return getMessage(e);
        }
    }
}
