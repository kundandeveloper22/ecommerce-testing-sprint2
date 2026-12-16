package com.ecommerce;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    @Test
    public void registerWithValidData() {
        boolean result = userService.register("Amit", "amit@test.com", "Amit1234");

        Assert.assertTrue(result);       // registration ho jana chahiye
    }

    @Test
    public void registerWithDuplicateEmail() {
        // rahul@test.com pehle se registered hai (BaseTest ne kiya tha)
        boolean result = userService.register("Rahul2", "rahul@test.com", "Pass1234");

        Assert.assertFalse(result);      // duplicate email reject hona chahiye
    }

    @Test
    public void registerWithInvalidEmail() {
        boolean result = userService.register("Amit", "amit.com", "Amit1234");   // @ nahi hai

        Assert.assertFalse(result);      // invalid email reject hona chahiye
    }

    @Test
    public void registerWithShortPassword() {
        boolean result = userService.register("Amit", "amit@test.com", "123");   // sirf 3 characters

        Assert.assertFalse(result);      // chhota password reject hona chahiye
    }

    @Test
    public void registerWithEmptyFields() {
        boolean result = userService.register("", "", "");

        Assert.assertFalse(result);      // khali fields reject hone chahiye
    }
}