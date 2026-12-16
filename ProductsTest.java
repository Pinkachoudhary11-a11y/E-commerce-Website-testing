package com.main;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.model.Products;
import com.service.Operations;
import com.service.OperationsImplementation;

public class ProductsTest {

    Operations op;

    @BeforeClass
    public void setUp() {
        op = new OperationsImplementation();
        System.out.println("--- Starting ProductTest ---");
    }

    @Test(priority = 1)
    public void validProduct() {
        Products p = new Products(101, "Mouse", 500.0);
        System.out.println("Product added: " + op.addProduct(p));
        Assert.assertTrue(op.addProduct(p));
    }

    @Test(priority = 2)
    public void invalidProduct() {
        Products p = new Products(0, "Mouse", -10.0);
        System.out.println("Product invalid: " + op.addProduct(p));
        Assert.assertFalse(op.addProduct(p));
    }

    @AfterClass
    public void tearDown() {
        op = null;
        System.out.println("--- Finished ProductTest ---");
    }
}