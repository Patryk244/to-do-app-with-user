package com.app.task.dao;

import com.app.task.Task;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Transactional
@Repository
public interface TaskDao extends CrudRepository<Task, Integer> {
    @Query
    List<Task> findUserIdInTask(@Param("TAKE_ID_USER") int TAKE_ID_USER);
}