package com.app.task;

import com.app.task.dao.*;
import com.app.user.User;
import com.app.user.dao.UserDao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TaskTestSuite {

    @Autowired
    private TaskDao taskDao;

    @Autowired
    private UserDao userDao;

    @BeforeEach
    void cleanup() {
        taskDao.deleteAll();
        userDao.deleteAll();
    }

    @Test
    void testUserTaskRelation() {
        // given
        User user1 = new User("john_doe", "Doe", 1995, 5,
                14, "john.doe@example.com", "Password123!");
        User user2 = new User("anna_smith", "Smith", 1998, 8,
                3, "anna.smith@example.com", "AnnaPass@21");

        Task task1 = new Task("Przygotowanie prezentacji dla klienta",
                "Stworzenie prezentacji na temat nowej strategii marketingowej. " +
                        "Dołączyć slajdy z danymi analitycznymi i planem działań.",
                ProgressTask.IN_PROGRESS);

        Task task2 = new Task("Sprawdzenie poprawności danych w bazie",
                "Weryfikacja rekordów dodanych do bazy danych ISSUES. " +
                        "Upewnienie się, że pola SUMMARY i DESCRIPTION nie są puste.",
                ProgressTask.COMPLETED);

        // przypisanie tasków
        user1.addTask(task1);
        user1.addTask(task2);

        user2.addTask(new Task("Przygotowanie raportu miesięcznego",
                "Raport z działań zespołu i osiągniętych KPI.",
                ProgressTask.IN_PROGRESS));

        // when
        userDao.save(user1);
        userDao.save(user2);

        List<Task> idTask = taskDao.findUserIdInTask(user1.getId());
        System.out.println("id task" + idTask.size());
        for (Task t : idTask) {
            System.out.println(t);
        }
        assertEquals(2, idTask.size());


    }
}
