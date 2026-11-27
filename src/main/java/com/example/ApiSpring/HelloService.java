package com.example.ApiSpring;

import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String getAboutMessage() {
        return "Hello World from HelloService!";
    }

    public String getLoginMessage() {
        return "User logged in successfully!";
    }
}