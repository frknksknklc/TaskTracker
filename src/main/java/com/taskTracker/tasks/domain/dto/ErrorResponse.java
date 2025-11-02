package com.taskTracker.tasks.domain.dto;

public record ErrorResponse(  int status,
                              String message,
                              String details) {

}
