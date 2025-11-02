package com.taskTracker.tasks.mappers;

import com.taskTracker.tasks.domain.dto.TaskDto;
import com.taskTracker.tasks.domain.entities.Task;

public interface TaskMapper {
    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
