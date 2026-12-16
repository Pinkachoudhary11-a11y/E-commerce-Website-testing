package com.main;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.model.Payment;
import com.service.Operations;
import com.service.OperationsImplementation;

public class PaymentTest {

    Operations op;

    @BeforeClass
    public void setUp() {
        op = new OperationsImplementation();
        System.out.println("--- Starting PaymentTest ---");
    }

    @Test(priority = 1)
    public void validPayment() {
        Payment pay = new Payment("1111222233334444", 500.0);
        System.out.println("Payment valid: " + op.pay(pay));
        Assert.assertTrue(op.pay(pay));
    }

    @Test(priority = 2)
    public void invalidPayment() {
        Payment pay = new Payment("1234", 500.0);
        System.out.println("Payment invalid: " + op.pay(pay));
        Assert.assertFalse(op.pay(pay));
    }

    @AfterClass
    public void tearDown() {
        op = null;
        System.out.println("--- Finished PaymentTest ---");
    }
}