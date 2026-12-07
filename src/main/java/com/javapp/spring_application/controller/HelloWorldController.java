package com.javapp.spring_application.controller;

import com.javapp.spring_application.domain.User;
import com.javapp.spring_application.service.HelloWorldService;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
    
    //@Autowired - indica pro spring que o atributo/dependencia tem que ser injetada na classe 
    private final HelloWorldService helloWorldService;
    
   
    public HelloWorldController(HelloWorldService helloWorldService){
    this.helloWorldService = helloWorldService;
    }
    
    @GetMapping("") 
    public String helloWorldGet(){
        return helloWorldService.helloService("User");
    }
    
    @PostMapping("/post")
    public String helloWorldPost(@RequestBody User body){
        return "Hello World " + body.getName(); 
    }
    @PostMapping("/post/{id}")
    public String helloWorldPostID(@PathVariable("id") String id, @RequestBody User body){
        return "Hello World " + body.getName() + " - ID: " + id; 
    }
    @PostMapping("/post/{id}/param")
    public String helloWorldPostPARAM(
        @PathVariable("id") String id,
        @RequestParam(value = "filter", defaultValue = "nenhum") String filter, 
        @RequestBody User body){
        return "Hello World " + 
            body.getName() + 
            " - ID: " + id +
            " filter: " + filter; 
    }


}
