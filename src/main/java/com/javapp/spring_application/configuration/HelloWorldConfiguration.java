package com.javapp.spring_application.configuration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
@Configuration 
public class HelloWorldConfiguration {
    
    @Bean
    //usada em classes de confguração para indicar pro spring que ele deve gerenciar os returnos dos metodos como um bena
    //no contexto da aplicação - criar instancias de classes de blibiotecas de terceiros que o spring n pode gerenciar
    //mapeia os metodos com @Bean para quando for utilizada 
    public String helloConfiguration(){
        return "Hello World Config";
    }
}
