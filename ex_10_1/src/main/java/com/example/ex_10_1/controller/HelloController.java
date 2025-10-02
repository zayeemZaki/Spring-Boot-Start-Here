package com.example.ex_10_1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {


    @GetMapping("/hello")
    @ResponseBody
    public String hello() {
        return "Hello there!";
    }
}
