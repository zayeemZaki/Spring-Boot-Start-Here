package com.example.ex_10_6.service;

import com.example.ex_10_6.exception.NotEnoughMoneyException;
import com.example.ex_10_6.model.PaymentDetails;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public PaymentDetails processPayment() {
        throw new NotEnoughMoneyException();
    }
}
