package com.gcmgroup.taskManager.controller;

import com.gcmgroup.taskManager.dto.CreateNoteDTO;
import com.gcmgroup.taskManager.dto.CreateNoteResponseDTO;
import com.gcmgroup.taskManager.entity.NoteEntity;
import com.gcmgroup.taskManager.service.NoteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/tasks/{taskId}/notes")
public class NoteController {

    private NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @GetMapping("")
    public ResponseEntity<ArrayList<NoteEntity>> getNotesForTaskId(@PathVariable("taskId") Long taskId) {
        var notes = noteService.getNotesForTaskId(taskId);
        return ResponseEntity.ok(notes);
        // return new ResponseEntity<>(notes, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<CreateNoteResponseDTO> createNoteForTaskId(@PathVariable("taskId") Long taskId, @RequestBody CreateNoteDTO createNote) {
        var note = noteService.createNoteForTaskId(taskId, createNote.getNoteTitle(), createNote.getNoteContent());

        return ResponseEntity.ok(new CreateNoteResponseDTO(taskId, note));
    }
}
