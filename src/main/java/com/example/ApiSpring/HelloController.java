package com.example.ApiSpring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/about")
    public String about() {
        return "hello world";
    }

    @GetMapping("/login")
    public String login() {
        return "logged in";
    }
}