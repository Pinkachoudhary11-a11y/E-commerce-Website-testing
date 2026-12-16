package com.main;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.model.Logout;
import com.service.Operations;
import com.service.OperationsImplementation;

public class LogoutTest {

    Operations op;

    @BeforeClass
    public void setUp() {
        op = new OperationsImplementation();
        System.out.println("--- Starting LogoutTest ---");
    }

    @Test(priority = 1)
    public void validLogout() {
        Logout out = new Logout("user@test.com", true);
        System.out.println("Logout success: " + op.logout(out));
        Assert.assertFalse(op.logout(out));
    }

    @Test(priority = 2)
    public void invalidLogout() {
        Logout out = new Logout("user@test.com", false);
        System.out.println("Logout blocked: " + op.logout(out));
        Assert.assertFalse(op.logout(out));
    }

    @AfterClass
    public void tearDown() {
        op = null;
        System.out.println("--- Finished LogoutTest ---");
    }
}