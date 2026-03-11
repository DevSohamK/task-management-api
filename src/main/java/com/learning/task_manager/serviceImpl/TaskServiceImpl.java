package com.learning.task_manager.serviceImpl;

import com.learning.task_manager.dto.TaskDTO;
import com.learning.task_manager.entity.Task;
import com.learning.task_manager.mapper.TaskMapper;
import com.learning.task_manager.service.TaskService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
                .filter(Task::isActive)
                .map(taskMapper::toTaskDTO)
                .toList();
    }

    @Override
    public TaskDTO findTaskById(Long taskId) {
        return taskList.stream()
                .filter(task -> task.getId() == taskId)
                .findFirst()
                .map(taskMapper::toTaskDTO)
                .orElse(null);
    }

    @Override
    public TaskDTO updateTaskById(TaskDTO updatedTaskDTO, Long taskId) {
        Task foundTask =  taskList.stream()
                .filter(task -> Objects.equals(task.getId(), taskId))
                .findFirst()
                .orElse(null);

        if(foundTask!=null){
            taskMapper.updateTask(foundTask, updatedTaskDTO);
            return taskMapper.toTaskDTO(foundTask);
        }
        else{
            throw new RuntimeException("Task with Id : " + taskId + "Not Found");
        }
    }

    @Override
    public void deleteTaskById(Long taskId) {
       Task foundTask =  taskList.stream()
                .filter(task -> Objects.equals(task.getId(), taskId) && task.isActive())
                .findFirst()
                .orElse(null);

        if(foundTask!=null){
            foundTask.setActive(false);
        }
        else{
            throw new RuntimeException("Task With Id : " + taskId + "Not Found");
        }
    }


}
