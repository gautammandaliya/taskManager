package com.gcmgroup.taskManager.service;

import com.gcmgroup.taskManager.entity.TaskEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;

@Service
public class TaskService {

    private ArrayList<TaskEntity> tasks = new  ArrayList<>();
    private long taskId = 1;

    public TaskEntity addTask(String taskTitle, String taskDescription, String taskDeadline) {
        TaskEntity task = new TaskEntity();
        task.setTaskId(taskId);
        task.setTaskTitle(taskTitle);
        task.setTaskDescription(taskDescription);
        // task.setTaskDeadLine(new Date(taskDeadline)); // TODO : validate date format (YYYY-MM-DD)

        tasks.add(task);
        taskId++;

        return task;
    }

    public ArrayList<TaskEntity> getTasks() {
        return tasks;
    }

    public TaskEntity getTaskById(long id) {
        for (TaskEntity task : tasks) {
            if (task.getTaskId() == id) {
                return task;
            }
        }
        return null;
    }
}
