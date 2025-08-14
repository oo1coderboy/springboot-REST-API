package net._coderboy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloWorldController {


    // HTTP GET REQUEST
    //http://localhost:8081/api/
    @GetMapping("/")
    public String homePage() {
        return "Welcome to the default route of controller." ;
    }
    // http://localhost:8081/api/hello
    @GetMapping("/hello")
    public String helloWorld(){
        return "Hello World!" ;
    }
}
