package com.huixin.taskmanager.service;

import com.huixin.taskmanager.dto.TaskDtos.TaskRequest;
import com.huixin.taskmanager.model.Task;
import com.huixin.taskmanager.model.User;
import com.huixin.taskmanager.repository.TaskRepository;
import com.huixin.taskmanager.repository.UserRepository;
import java.time.LocalDate;
import java.util.List;
import javax.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
    private final TaskRepository tasks;
    private final UserRepository users;

    public TaskService(TaskRepository tasks, UserRepository users) {
        this.tasks = tasks;
        this.users = users;
    }

    public List<Task> search(String status, Long assigneeId, LocalDate dueBefore, String keyword) {
        return tasks.search(emptyToNull(status), assigneeId, dueBefore, emptyToNull(keyword));
    }

    public Task create(TaskRequest request) {
        Task task = new Task();
        apply(task, request);
        return tasks.save(task);
    }

    public Task update(Long id, TaskRequest request) {
        Task task = tasks.findById(id).orElseThrow(() -> new EntityNotFoundException("Task not found"));
        apply(task, request);
        return tasks.save(task);
    }

    public Task updateStatus(Long id, String status) {
        Task task = tasks.findById(id).orElseThrow(() -> new EntityNotFoundException("Task not found"));
        task.setStatus(status);
        return tasks.save(task);
    }

    public void delete(Long id) {
        tasks.deleteById(id);
    }

    private void apply(Task task, TaskRequest request) {
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());
        task.setNewsKeyword(request.getNewsKeyword());
        task.setAssignee(resolveUser(request.getAssigneeId()));
        task.setMentor(resolveUser(request.getMentorId()));
    }

    private User resolveUser(Long id) {
        if (id == null) {
            return null;
        }
        return users.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));
    }

    private String emptyToNull(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }
}
