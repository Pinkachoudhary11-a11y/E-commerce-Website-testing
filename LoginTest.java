package com.main;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.model.Login;
import com.service.Operations;
import com.service.OperationsImplementation;

public class LoginTest {

    Operations op;

    @BeforeClass
    public void setUp() {
        op = new OperationsImplementation();
        System.out.println("--- Starting LoginTest ---");
    }

    @Test(priority = 1)
    public void validLogin() {
        Login l = new Login("user@test.com", "1234");
        System.out.println("Login valid: " + op.login(l));
        Assert.assertTrue(op.login(l));
    }

    @Test(priority = 2)
    public void invalidLogin() {
        Login l = new Login("user@test.com", "0000");
        System.out.println("Login invalid: " + op.login(l));
        Assert.assertFalse(op.login(l));
    }

    @AfterClass
    public void tearDown() {
        op = null;
        System.out.println("--- Finished LoginTest ---");
    }
}