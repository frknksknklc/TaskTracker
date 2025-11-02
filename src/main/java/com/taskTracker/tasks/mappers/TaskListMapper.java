package com.taskTracker.tasks.mappers;

import com.taskTracker.tasks.domain.dto.TaskListDto;
import com.taskTracker.tasks.domain.entities.TaskList;

public interface TaskListMapper {
    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
