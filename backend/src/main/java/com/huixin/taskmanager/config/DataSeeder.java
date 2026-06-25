package com.huixin.taskmanager.config;

import com.huixin.taskmanager.model.Task;
import com.huixin.taskmanager.model.User;
import com.huixin.taskmanager.repository.TaskRepository;
import com.huixin.taskmanager.repository.UserRepository;
import java.time.LocalDate;
import java.util.Arrays;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(UserRepository users, TaskRepository tasks) {
        return args -> {
            if (users.count() > 0) {
                return;
            }
            User mentor = users.save(new User("mentor", "123456", "Nitao", "MENTOR"));
            User intern = users.save(new User("intern", "123456", "Intern A", "INTERN"));

            Task t1 = new Task("Spring Boot API development", "Implement RESTful task CRUD APIs.", "IN_PROGRESS", "HIGH", intern, mentor, LocalDate.now().plusDays(2), "Spring Boot");
            Task t2 = new Task("Vue task board", "Build card/table views and editor dialog.", "TODO", "MEDIUM", intern, mentor, LocalDate.now().plusDays(4), "Vue3");
            Task t3 = new Task("Write design document", "Summarize architecture, tables and AI usage.", "DONE", "LOW", intern, mentor, LocalDate.now().minusDays(1), "AI tools");
            tasks.saveAll(Arrays.asList(t1, t2, t3));
        };
    }
}
