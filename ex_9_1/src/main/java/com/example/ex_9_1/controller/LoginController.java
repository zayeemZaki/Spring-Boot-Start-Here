package com.example.ex_9_1.controller;

import com.example.ex_9_1.services.LoginProcessor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/")
    public String loginGet() {
        return "login.html";
    }

    @PostMapping("/")
    public String loginPost(@RequestParam String username, @RequestParam String password, LoginProcessor loginProcessor, Model model) {
        var loggedIn = loginProcessor.login();

        if (loggedIn) model.addAttribute("message", "You're now logged in!");
        else model.addAttribute("message", "Login Failed!");

        return "login.html";
    }
}
