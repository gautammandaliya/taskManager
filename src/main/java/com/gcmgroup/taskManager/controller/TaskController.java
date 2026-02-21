package com.gcmgroup.taskManager.controller;

import com.gcmgroup.taskManager.dto.CreateTaskDTO;
import com.gcmgroup.taskManager.entity.TaskEntity;
import com.gcmgroup.taskManager.service.TaskService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.config.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/create")
    public ResponseEntity<TaskEntity> createTask(@RequestBody CreateTaskDTO createTask) {
        var createdTask = taskService.addTask(createTask.getTaskTitle(), createTask.getTaskDescription(), createTask.getTaskDeadline());
        return ResponseEntity.ok(createdTask);
        // return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    @GetMapping("/all")
    public ResponseEntity<List<TaskEntity>> getAllTasks() {
        var tasks = taskService.getTasks();
        return ResponseEntity.ok(tasks);
        // return new ResponseEntity(tasks, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskEntity> getTaskById(@PathVariable("id") Long id) {
        var task = taskService.getTaskById(id);

        if(task == null) {
            return ResponseEntity.notFound().build();
            // return new ResponseEntity(HttpStatus.NOT_FOUND);
        }

        return ResponseEntity.ok(task);
        // return new ResponseEntity(task, HttpStatus.OK);
    }
}
