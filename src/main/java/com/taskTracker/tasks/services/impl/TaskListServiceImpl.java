package com.taskTracker.tasks.services.impl;

import com.taskTracker.tasks.domain.entities.TaskList;
import com.taskTracker.tasks.repository.TaskListRepository;
import com.taskTracker.tasks.services.TaskListService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskListServiceImpl implements TaskListService {

    private final TaskListRepository taskListRepository;

    public TaskListServiceImpl(TaskListRepository taskListRepository) {
        this.taskListRepository = taskListRepository;
    }

    @Override
    public List<TaskList> listTaskLists() {
        return taskListRepository.findAll();
    }

    @Override
    public TaskList createTaskList(TaskList taskList) {
        if(taskList.getId() != null) {
            throw new IllegalArgumentException("Task List already has an ID !");
        }
        if(taskList.getTitle() == null || taskList.getTitle().isBlank()) {
            throw  new IllegalArgumentException(("Task list title must be present"));
        }
        LocalDateTime now = LocalDateTime.now();
        return taskListRepository.save(new TaskList(
                null,
                taskList.getTitle(),
                taskList.getDescription(),
                null,
                now,
                now
        ));

    }

    @Override
    public Optional<TaskList> getTaskList(UUID id) {
        return taskListRepository.findById(id);
    }
    @Transactional
    @Override
    public TaskList updateTaskList(UUID taskListId, TaskList taskList) {
        if(taskList.getId() == null) {
            throw  new IllegalArgumentException("Task List must have an Id !");
        }
        if(!Objects.equals(taskList.getId(),taskListId)){
            throw new IllegalArgumentException("Attempting to change task list ID, this is not permitted!");
        }
        TaskList existingTasklist =
                taskListRepository.findById(taskListId).
                        orElseThrow(()-> new IllegalArgumentException("Task List not found"));

        existingTasklist.setTitle(taskList.getTitle());
        existingTasklist.setDescription(taskList.getDescription());
        existingTasklist.setUpdated(LocalDateTime.now());
        return taskListRepository.save(existingTasklist);

    }

    @Override
    public void deleteTaskList(UUID taskListId) {
        taskListRepository.deleteById(taskListId);
    }
}
