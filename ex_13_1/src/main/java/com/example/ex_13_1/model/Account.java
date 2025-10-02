package com.example.ex_13_1.model;

import java.math.BigDecimal;

public class Account {

    private Long id;
    private String name;
    private BigDecimal amount;

    public Long getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }




}
