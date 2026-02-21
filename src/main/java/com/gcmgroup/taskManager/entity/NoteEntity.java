package com.gcmgroup.taskManager.entity;

import lombok.Data;

@Data
public class NoteEntity {

    private Long noteId;
    private String noteTitle;
    private String noteContent;
}
