package com.example.ex_14_1.model;

import org.springframework.data.annotation.Id;

import java.math.BigDecimal;

public class Account {

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Id
    private long id;

    private String name;
    private BigDecimal amount;


}
