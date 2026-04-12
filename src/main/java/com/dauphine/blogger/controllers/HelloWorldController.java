package com.dauphine.blogger.controllers;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController


@Tag(
        name ="Hello word API ",
        description = "My first hello word endpoints"
)
@OpenAPIDefinition(
        info = @Info(
                title = "BloggerBox API",
                version = "1.0",
                description = "Blogger-box endpoints and apis ",
                contact = @Contact( name = "Support BloggerBox")
                )
        )


public class HelloWorldController {

    @GetMapping("hello-word")
    public String sayHello() {
        return "Hello, World!";
    }

    @GetMapping("hello")
    @Operation(
            summary = "Hello by name endpoint"
    )
    public String helloByName(@RequestParam String name) {
        return "Hello, " + name + "!";
    }

    @GetMapping("hello/{name}")
    @Operation(
            summary = "Hello by name endpoint",
            description = "Returns 'hello{name}' by path variable"
    )
    public String helloPath(@PathVariable String name) {
        return "Hello, " + name + "!";
    }



}
