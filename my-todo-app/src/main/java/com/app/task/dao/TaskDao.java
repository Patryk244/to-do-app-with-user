package com.app.task.dao;

import com.app.task.Task;
import jakarta.transaction.Transactional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Transactional
@Repository
public interface TaskDao extends CrudRepository<Task, Integer> {
}