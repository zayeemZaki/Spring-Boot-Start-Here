package com.example.ex_12_2.model;

import java.math.BigDecimal;

public class Purchase {

    private String product;
    private int id;
    private BigDecimal price;

    public void setId(int id) {
        this.id = id;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getProduct() {
        return product;
    }
}
