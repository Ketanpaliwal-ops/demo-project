package com.example.demo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HelloController {
    @GetMapping("/hello")  // mapping the hello method to the /hello endpoint
    public String hello(){
        return "<h1>Hello, World!</h1>";
    }
    @GetMapping("/bye")  // mapping the hello method to the /hello endpoint
    public String green(){
        return "<h1>bye bye murak</h1>";
    }
    @GetMapping("/book")
    public String book(){
        return "<h1>Book Information</h1>";
    }
}
