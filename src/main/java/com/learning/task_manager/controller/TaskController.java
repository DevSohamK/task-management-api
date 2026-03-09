package com.learning.task_manager.controller;

import com.learning.task_manager.dto.TaskDTO;
import com.learning.task_manager.service.TaskService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("api/v1/tasks")
@AllArgsConstructor
public class TaskController {

    private TaskService taskService;

    @PostMapping("")
    ResponseEntity<?> saveTask(@RequestBody TaskDTO newTask){
        return ResponseEntity.status(HttpStatus.OK).body(taskService.addNewTask(newTask));
    }

    @GetMapping("")
    ResponseEntity<?> getAllTasks(){
        return ResponseEntity.status(HttpStatus.OK).body(taskService.getAllTasks());
    }
}
