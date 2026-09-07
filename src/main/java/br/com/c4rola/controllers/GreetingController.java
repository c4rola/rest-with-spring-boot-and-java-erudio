package br.com.c4rola.controllers;

import br.com.c4rola.model.Greeting;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;

@RestController //indica que essa classe vai devolver dados em JSON
public class GreetingController {

    private static final String template = "Hello, %s!";
    private final AtomicLong counter = new AtomicLong();


    //
    @RequestMapping("/greeting")//mapeia a URL /greeting
    public Greeting greeting(@RequestParam (value = "name", defaultValue = "World") String name){  //pega os parametros da query string
        return new Greeting(counter.incrementAndGet(), String.format(template, name));
    }
}
