package com.app.task;


import com.app.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "TASKS")
public class Task {
    private int id;
    private String title;
    private String description;
    private ProgressTask status;
    private User user;


    public Task() {}

    public Task(String title, String description, ProgressTask status) {
        this.title = title;
        this.description = description;
        this.status = status;
    }
    @Id
    @GeneratedValue
    @NotNull
    @Column(name = "TASK_ID", unique = true)
    public int getId() {
        return id;
    }

    private void setId(int id) {
        this.id = id;
    }

    @NotNull
    @Column(name = "TASK_NAME")
    public String getTitle() {
        return title;
    }

    private void setTitle(String title) {
        this.title = title;
    }

    @Column(name = "TASK_DESCRIPTION")
    public String getDescription() {
        return description;
    }

    private void setDescription(String description) {
        this.description = description;
    }

    @NotNull
    @Column(name = "TASK_STATUS")
    public ProgressTask getStatus() {
        return status;
    }

    private void setStatus(ProgressTask status) {
        this.status = status;
    }

    @ManyToOne
    @JoinColumn(name = "USER_ID")
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
