package com.learning.task_manager.service;

import com.learning.task_manager.dto.TaskDTO;
import com.learning.task_manager.entity.Task;

import java.util.List;

public interface TaskService {
    TaskDTO addNewTask(TaskDTO newTask);
    List<TaskDTO> getAllTasks();
}
