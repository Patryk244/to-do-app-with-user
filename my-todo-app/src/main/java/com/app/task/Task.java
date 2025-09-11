package com.app.task;

import com.app.user.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@NamedQuery(
        name = "Task.findUserIdInTask",
        query = "FROM Task WHERE user.id = :TAKE_ID_USER")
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

    public void setStatus(ProgressTask status) {
        this.status = status;
    }

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "USER_ID")
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "title=" + title + ", description=" + description + ", status=" + status + ", user=" + user.getId();
    }
}
