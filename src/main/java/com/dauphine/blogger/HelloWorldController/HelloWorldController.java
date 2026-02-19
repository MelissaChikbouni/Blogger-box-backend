package com.dauphine.blogger.HelloWorldController;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HelloWorldController {
    @GetMapping("hello-word")
    public String sayHello() {
        return "Hello, World!";
    }

    @GetMapping("hello")
    public String helloBName(@RequestParam String name) {
        return "Hello, " + name + "!";
    }

    @GetMapping("hello/{name}")
    public String helloPath(@PathVariable String name) {
        return "Hello, " + name + "!";
    }



}
