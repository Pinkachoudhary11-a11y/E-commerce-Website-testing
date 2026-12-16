package com.service;

import com.model.Login;
import com.model.Logout;
import com.model.Payment;
import com.model.Products;
import com.model.Registration;

public class OperationsImplementation extends Operations {

    @Override
    public boolean register(Registration reg) {
        return !reg.getEmail().isEmpty() && reg.getPass().length() >= 4;
    }

    @Override
    public boolean login(Login log) {
        return log.getEmail().equals("user@test.com") && log.getPass().equals("1234");
    }

    @Override
    public boolean addProduct(Products prod) {
        return prod.getId() > 0 && prod.getPrice() > 0;
    }

    @Override
    public boolean pay(Payment pay) {
        return pay.getCardNo().length() == 16 && pay.getAmt() > 0;
    }

    @Override
    public boolean logout(Logout out) {
        if (out.isActive()) {
            out.setActive(false);
            return true;
        }
        return false;
    }
}