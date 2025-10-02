package com.example.ex_9_3.controller;

import com.example.ex_9_3.services.LoggerUserManagementService;
import com.example.ex_9_3.services.LoginCountService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {

    private LoggerUserManagementService loggerUserManagementService;
    private LoginCountService loginCountService;

    public MainController(LoggerUserManagementService loggerUserManagementService, LoginCountService loginCountService) {
        this.loggerUserManagementService = loggerUserManagementService;
        this.loginCountService = loginCountService;
    }

    @GetMapping("/main")
    public String home(@RequestParam(required = false) String logout, Model model) {

        if (logout != null) loggerUserManagementService.setName(null);

        String username = loggerUserManagementService.getName();
        if (username == null) return "redirect:/";

        Integer count = loginCountService.getCount();

        model.addAttribute("username", username);
        model.addAttribute("loginCount", count);
        return "main.html";
    }
}
