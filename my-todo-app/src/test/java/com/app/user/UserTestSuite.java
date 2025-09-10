package com.app.user;

import com.app.user.dao.UserDao;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class UserTestSuite {

    @Autowired
    private UserDao userDao;

    @AfterEach
    void deleteAll() {
        userDao.deleteAll();
    }

    @Test
    void createUsers() {
        User user1 = new User("john_doe", "Doe", 1995, 5, 14, "john.doe@example.com", "Password123!");
        User user2 = new User("anna_smith", "Smith", 1998, 8, 3, "anna.smith@example.com", "AnnaPass@21");
        User user3 = new User("michael_brown", "Brown", 1992, 11, 27, "michael.brown@example.com", "MikeSecure#9");
        User user4 = new User("sarah_wilson", "Wilson", 2000, 1, 10, "sarah.wilson@example.com", "Sarah*2022");
        User user5 = new User("david_clark", "Clark", 1987, 3, 22, "david.clark@example.com", "DavidC@2023");
        userDao.save(user1);
        userDao.save(user2);
        userDao.save(user3);
        userDao.save(user4);
        userDao.save(user5);
        int userOneID = user1.getId();
        Optional<User> users = userDao.findById(userOneID);
        assertEquals("john_doe", users.get().getUsername());
        assertTrue(users.isPresent());
    }
}