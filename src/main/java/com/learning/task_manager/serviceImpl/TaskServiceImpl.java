package com.learning.task_manager.serviceImpl;

import com.learning.task_manager.dto.TaskDTO;
import com.learning.task_manager.entity.Task;
import com.learning.task_manager.mapper.TaskMapper;
import com.learning.task_manager.service.TaskService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@AllArgsConstructor
public class TaskServiceImpl implements TaskService {
    private TaskMapper taskMapper;
    List<Task> taskList = new ArrayList<>();

    @Override
    public TaskDTO addNewTask(TaskDTO newTask) {
        Task newlyCreatedTask = taskMapper.toTask(newTask);
        taskList.add(newlyCreatedTask);
        return taskMapper.toTaskDTO(newlyCreatedTask);
    }

    @Override
    public List<TaskDTO> getAllTasks() {
        return taskList.stream()
                .map(taskMapper::toTaskDTO)
                .toList();
    }
}
