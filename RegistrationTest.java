package com.main;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.model.Registration;
import com.service.Operations;
import com.service.OperationsImplementation;

public class RegistrationTest {

    Operations op;

    @BeforeClass
    public void setUp() {
        op = new OperationsImplementation();
        System.out.println("--- Starting RegistrationTest ---");
    }

    @Test(priority = 1)
    public void validReg() {
        Registration r = new Registration("Archana", "user@test.com", "1234");
        System.out.println("Registration valid: " + op.register(r));
        Assert.assertTrue(op.register(r));
    }

    @Test(priority = 2)
    public void invalidReg() {
        Registration r = new Registration("Archana", "", "12");
        System.out.println("Registration invalid: " + op.register(r));
        Assert.assertFalse(op.register(r));
    }

    @AfterClass
    public void tearDown() {
        op = null;
        System.out.println("--- Finished RegistrationTest ---");
    }
}