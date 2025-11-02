package com.taskTracker.tasks.domain.dto;

import com.taskTracker.tasks.domain.entities.TaskPriority;
import com.taskTracker.tasks.domain.entities.TaskStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskDto(UUID id,
                      String title,
                      String description,
                      LocalDateTime dueDate,
                      TaskPriority priority,
                      TaskStatus status ) {

}
