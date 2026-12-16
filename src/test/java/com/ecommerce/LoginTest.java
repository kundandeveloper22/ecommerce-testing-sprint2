package com.ecommerce;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void loginWithValidCredentials() {
        boolean result = userService.login("rahul@test.com", "Pass1234");

        Assert.assertTrue(result);                    // login hona chahiye
        Assert.assertTrue(userService.isLoggedIn());  // aur status "logged in" hona chahiye
    }

    @Test
    public void loginWithWrongPassword() {
        boolean result = userService.login("rahul@test.com", "wrong");

        Assert.assertFalse(result);                   // login nahi hona chahiye
    }

    @Test
    public void loginWithUnregisteredEmail() {
        boolean result = userService.login("nobody@test.com", "Pass1234");

        Assert.assertFalse(result);                   // login nahi hona chahiye
    }

    @Test
    public void loginWithEmptyValues() {
        boolean result = userService.login("", "");

        Assert.assertFalse(result);                   // login nahi hona chahiye
    }
}