package com.example.ex_10_2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController{

    @GetMapping("/hello")
    public String hello() {
        return "hello!";
    }

    @GetMapping("/ciao")
    public String ciao() {
        return "Ciao";
    }
}
