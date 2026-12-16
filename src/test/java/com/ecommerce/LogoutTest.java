package com.ecommerce;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    @Test
    public void logoutAfterLogin() {
        userService.login("rahul@test.com", "Pass1234");     // pehle login karo

        boolean result = userService.logout();               // phir logout karo

        Assert.assertTrue(result);                           // logout hona chahiye
        Assert.assertFalse(userService.isLoggedIn());        // ab login nahi hona chahiye
    }

    @Test
    public void logoutWithoutLogin() {
        boolean result = userService.logout();               // bina login ke logout

        Assert.assertFalse(result);                          // logout nahi hona chahiye
    }

    @Test
    public void productsNotVisibleAfterLogout() {
        userService.login("rahul@test.com", "Pass1234");     // login
        userService.logout();                                // logout

        int count = productService.getAllProducts().size();  // products ginti

        Assert.assertEquals(count, 0);                       // logout ke baad 0 products
    }
}