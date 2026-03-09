package com.learning.task_manager.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
@NoArgsConstructor
@Getter
@Setter
@ToString
public class TaskDTO {
    private Long id;
    private String title;
    private String description;
    private String status;
    private String Priority;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
    private boolean isActive;
}
