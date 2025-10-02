package com.example.ex_9_3.services;

import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.ApplicationScope;

@Service
@ApplicationScope
public class LoginCountService {

    private int count = 0;

    public void increment() {
        this.count++;
    }

    public int getCount() {
        return count;
    }
}
