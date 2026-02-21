package com.gcmgroup.taskManager.dto;

import com.gcmgroup.taskManager.entity.NoteEntity;
import com.gcmgroup.taskManager.entity.TaskEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponseDTO {

    // Option 1
    /* private TaskEntity taskEntity;
    private ArrayList<NoteEntity> noteEntities; */

    // Option 2
    private Long taskId;
    private String taskTitle;
    private String taskDescription;
    private Date taskDeadLine;
    private Boolean taskStatus;
    private ArrayList<NoteEntity> noteEntities;
}