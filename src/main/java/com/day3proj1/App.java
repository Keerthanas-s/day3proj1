package com.day3proj1;

import com.day3proj1.models.User;
import com.day3proj1.services.UserService;
import com.day3proj1.exceptions.InvalidAgeExceptions;

public class App {

    public static void main(String[] args) {
        UserService userService = new UserService();

        User u1 = new User("Keerthana", 21);
        User u2 = new User("Akshaya", 20);
        User u3 = new User("Ravi", 15); // underage — will throw exception

        // Try-catch for each user individually
        try {
            userService.RegisterUser(u1);
            System.out.println(u1.getName() + " registered successfully.");
        } catch (InvalidAgeExceptions e) {
            System.out.println("Failed to register " + u1.getName() + ": " + e.getMessage());
        }

        try {
            userService.RegisterUser(u2);
            System.out.println(u2.getName() + " registered successfully.");
        } catch (InvalidAgeExceptions e) {
            System.out.println("Failed to register " + u2.getName() + ": " + e.getMessage());
        }

        try {
            userService.RegisterUser(u3);
            System.out.println(u3.getName() + " registered successfully.");
        } catch (InvalidAgeExceptions e) {
            System.out.println("Failed to register " + u3.getName() + ": " + e.getMessage());
        }
    }
}