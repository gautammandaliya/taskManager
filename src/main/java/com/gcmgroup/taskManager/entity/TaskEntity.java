package com.gcmgroup.taskManager.entity;

import lombok.Data;

import java.util.ArrayList;
import java.util.Date;

@Data
public class TaskEntity {
    private Long taskId;
    private String taskTitle;
    private String taskDescription;
    private Date taskDeadLine;
    private Boolean taskStatus = false;
}
