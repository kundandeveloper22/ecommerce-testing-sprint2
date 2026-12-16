package com.ecommerce;

import java.util.ArrayList;

public class UserService {
    private ArrayList<User> users = new ArrayList<>();
    private boolean loggedIn = false;

    public boolean register(String name, String email, String password) {
        if (name == null || name.isEmpty() || email == null || email.isEmpty()
                || password == null || password.isEmpty()) {
            return false;                       // empty field
        }
        if (!email.contains("@") || !email.contains(".")) {
            return false;                       // invalid email
        }
        if (password.length() < 6) {
            return false;                       // short password
        }
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return false;                   // duplicate email
            }
        }
        users.add(new User(name, email, password));
        return true;
    }

    public boolean login(String email, String password) {
        if (email == null || password == null) {
            return false;
        }
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(password)) {
                loggedIn = true;                // login ho gaya
                return true;
            }
        }
        return false;
    }

    public boolean logout() {
        if (loggedIn == true) {
            loggedIn = false;                   // logout ho gaya
            return true;
        } else {
            return false;                       // pehle se logout tha
        }
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }
}
