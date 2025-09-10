package com.app.task;

import com.app.task.dao.TaskDao;
import com.app.user.dao.UserDao;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TaskTestSuite {
    @Autowired
    private TaskDao taskDao;

    @Autowired
    private UserDao userDao;

    @Test
    void createTaskAndUser() {
        Task task = new Task();
    }
}