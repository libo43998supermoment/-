package com.huixin.taskmanager.repository;

import com.huixin.taskmanager.model.Task;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TaskRepository extends JpaRepository<Task, Long> {
    @Query("select t from Task t where " +
            "(:status is null or t.status = :status) and " +
            "(:assigneeId is null or t.assignee.id = :assigneeId) and " +
            "(:dueBefore is null or t.dueDate <= :dueBefore) and " +
            "(:keyword is null or lower(t.title) like lower(concat('%', :keyword, '%')) or lower(t.description) like lower(concat('%', :keyword, '%')))")
    List<Task> search(@Param("status") String status,
                      @Param("assigneeId") Long assigneeId,
                      @Param("dueBefore") LocalDate dueBefore,
                      @Param("keyword") String keyword);
}
