package com.gcmgroup.taskManager.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
public class UpdateTaskDTO {

    private String taskDescription;
    private String taskDeadline;
    private Boolean taskStatus;
}
