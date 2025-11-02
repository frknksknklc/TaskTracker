package com.taskTracker.tasks.domain.dto;

import com.taskTracker.tasks.domain.entities.TaskPriority;
import com.taskTracker.tasks.domain.entities.TaskStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record TaskListDto(UUID id,
                          String title,
                          String description,
                          Integer count,
                          Double progress,
                          List<TaskDto> tasks
                          ) {
}
