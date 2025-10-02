package com.example.ex_9_3.component;

import com.example.ex_9_3.services.LoggerUserManagementService;
import com.example.ex_9_3.services.LoginCountService;
import org.springframework.stereotype.Component;

@Component
public class LoginProcessor {

    private String username;
    private  String password;

    private final LoginCountService loginCountService;
    private final LoggerUserManagementService loggerUserManagementService;

    public LoginProcessor(LoggerUserManagementService loggerUserManagementService, LoginCountService loginCountService) {
        this.loginCountService = loginCountService;
        this.loggerUserManagementService = loggerUserManagementService;
    }

    public boolean login() {
        String username = this.getUsername();
        String password = this.getPassword();

        boolean loginResult = false;
        if ("zayeem".equals(username) && "password".equals(password)) {
            loginResult = true;
            loggerUserManagementService.setName(username);
            loginCountService.increment();
        }
        return loginResult;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }
}
