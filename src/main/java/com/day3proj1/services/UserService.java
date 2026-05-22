package com.day3proj1.services;

import com.day3proj1.models.User;
import com.day3proj1.exceptions.InvalidAgeExceptions;

public class UserService {

    public void RegisterUser(User user) throws InvalidAgeExceptions {
        if (user.getAge() < 18) {
            throw new InvalidAgeExceptions(
                "User '" + user.getName() + "' cannot be registered. Age " 
                + user.getAge() + " is below the minimum required age of 18."
            );
        }
        System.out.println("User registered successfully: " + user);
    }
}
