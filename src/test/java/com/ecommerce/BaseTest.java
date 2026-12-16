package com.ecommerce;
import org.testng.annotations.*;

public class BaseTest {
    UserService userService;
    ProductService productService;

    @BeforeClass
    public void beforeClass() {
        System.out.println("Test class start: " + this.getClass().getSimpleName());
    }

    @BeforeMethod
    public void setUp() {
        userService = new UserService();                  // har test ke liye naya object
        productService = new ProductService(userService);
        userService.register("Rahul", "rahul@test.com", "Pass1234");   // ek user pehle se
    }

    @AfterMethod
    public void tearDown() {
        userService = null;
        productService = null;
    }

    @AfterClass
    public void afterClass() {
        System.out.println("Test class end: " + this.getClass().getSimpleName());
    }
}
