package com.ecommerce;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    @Test
    public void viewProductsAfterLogin() {
        userService.login("rahul@test.com", "Pass1234");     // pehle login karo

        int count = productService.getAllProducts().size();  // products ginti

        Assert.assertEquals(count, 3);                       // 3 products dikhne chahiye
    }

    @Test
    public void viewProductsWithoutLogin() {
        int count = productService.getAllProducts().size();  // bina login ke ginti

        Assert.assertEquals(count, 0);                       // koi product nahi dikhna chahiye
    }

    @Test
    public void searchExistingProduct() {
        userService.login("rahul@test.com", "Pass1234");     // login

        Product p = productService.searchProduct("Laptop");  // Laptop dhoondo

        Assert.assertNotNull(p);                             // product mil jana chahiye
        Assert.assertEquals(p.getName(), "Laptop");          // naam sahi hona chahiye
        Assert.assertEquals(p.getPrice(), 50000.0);          // price sahi honi chahiye
    }

    @Test
    public void searchNonExistingProduct() {
        userService.login("rahul@test.com", "Pass1234");     // login

        Product p = productService.searchProduct("Car");     // Car dhoondo (list mein nahi hai)

        Assert.assertNull(p);                                // kuch nahi milna chahiye
    }
}