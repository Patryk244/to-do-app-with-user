package com.app.user;

import com.app.task.Task;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.*;
import java.time.LocalDate;

@Entity
@Table(name = "USERS")
public class User {

    private int id;
    private String username;
    private String lastname;
    private LocalDate dateBorn;
    private String email;
    private String password;
    private List<Task> tasks = new ArrayList<>();

    public User() {
    }

    public User(String username, String lastname, int year, int month, int day, String email, String password) {
        this.username = username;
        this.lastname = lastname;
        this.dateBorn = LocalDate.of(year, month, day);
        this.email = email;
        this.password = password;
    }


    @Id
    @GeneratedValue
    @NotNull
    @Column(name = "USER_ID", unique = true)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @NotNull
    @Column(name = "USERNAME")
    public String getUsername() {
        return username;
    }

    private void setUsername(String username) {
        this.username = username;
    }

    @NotNull
    @Column(name = "LASTNAME")
    public String getLastname() {
        return lastname;
    }

    private void setLastname(String lastname) {
        this.lastname = lastname;
    }

    @NotNull
    @Column(name = "CREATED_ACCOUNT_DATE")
    public LocalDate getDateBorn() {
        return dateBorn;
    }

    private void setDateBorn(LocalDate dateBorn) {
        this.dateBorn = dateBorn;
    }

    @NotNull
    @Column(name = "EMAIL", unique = true)
    public String getEmail() {
        return email;
    }

    private void setEmail(String email) {
        this.email = email;
    }

    @NotNull
    @Column(name = "PASSWORD")
    public String getPassword() {
        return password;
    }


    private void setPassword(String password) {
        this.password = password;
    }

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    public void addTask(Task task) {
        tasks.add(task);
        task.setUser(this);
    }

    public void removeTask(Task task) {
        tasks.remove(task);
        task.setUser(null);
    }
}