package com.huixin.taskmanager.controller;

import com.huixin.taskmanager.model.Task;
import com.huixin.taskmanager.repository.TaskRepository;
import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final TaskRepository tasks;

    public DashboardController(TaskRepository tasks) {
        this.tasks = tasks;
    }

    @GetMapping
    public Map<String, Object> stats() {
        Map<String, Long> status = new HashMap<>();
        for (Task task : tasks.findAll()) {
            status.put(task.getStatus(), status.getOrDefault(task.getStatus(), 0L) + 1);
        }
        Map<String, Object> result = new HashMap<>();
        result.put("total", tasks.count());
        result.put("status", status);
        return result;
    }
}
