package com.huixin.taskmanager.dto;

import java.time.LocalDate;
import javax.validation.constraints.NotBlank;

public class TaskDtos {
    public static class TaskRequest {
        @NotBlank
        private String title;
        private String description;
        @NotBlank
        private String status;
        @NotBlank
        private String priority;
        private Long assigneeId;
        private Long mentorId;
        private LocalDate dueDate;
        private String newsKeyword;

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public String getPriority() { return priority; }
        public void setPriority(String priority) { this.priority = priority; }
        public Long getAssigneeId() { return assigneeId; }
        public void setAssigneeId(Long assigneeId) { this.assigneeId = assigneeId; }
        public Long getMentorId() { return mentorId; }
        public void setMentorId(Long mentorId) { this.mentorId = mentorId; }
        public LocalDate getDueDate() { return dueDate; }
        public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
        public String getNewsKeyword() { return newsKeyword; }
        public void setNewsKeyword(String newsKeyword) { this.newsKeyword = newsKeyword; }
    }
}
