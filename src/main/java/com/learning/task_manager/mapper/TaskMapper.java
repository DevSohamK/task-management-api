package com.learning.task_manager.mapper;

import com.learning.task_manager.dto.TaskDTO;
import com.learning.task_manager.entity.Task;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Component
public class TaskMapper {
    public Task toTask(TaskDTO newTask){
        Task newlyCreatedTask = new Task();
        newlyCreatedTask.setId(newTask.getId());
        newlyCreatedTask.setTitle(newTask.getTitle());
        newlyCreatedTask.setDescription(newTask.getDescription());
        newlyCreatedTask.setActive(newTask.isActive());
        newlyCreatedTask.setStatus(newTask.getStatus());
        newlyCreatedTask.setPriority(newTask.getPriority());
        newlyCreatedTask.setCreatedAt(newTask.getCreatedAt());
        newlyCreatedTask.setCreatedBy(newTask.getCreatedBy());
        newlyCreatedTask.setUpdatedAt(newTask.getUpdatedAt());
        newlyCreatedTask.setUpdatedBy(newTask.getUpdatedBy());
        newlyCreatedTask.setDueDate(newTask.getDueDate());
        return newlyCreatedTask;
    }

    public TaskDTO toTaskDTO(Task taskEnt){
        TaskDTO taskResponse = new TaskDTO();
        taskResponse.setId(taskEnt.getId());
        taskResponse.setTitle(taskEnt.getTitle());
        taskResponse.setDescription(taskEnt.getDescription());
        taskResponse.setActive(taskEnt.isActive());
        taskResponse.setStatus(taskEnt.getStatus());
        taskResponse.setPriority(taskEnt.getPriority());
        taskResponse.setCreatedAt(taskEnt.getCreatedAt());
        taskResponse.setCreatedBy(taskEnt.getCreatedBy());
        taskResponse.setUpdatedAt(taskEnt.getUpdatedAt());
        taskResponse.setUpdatedBy(taskEnt.getUpdatedBy());
        taskResponse.setDueDate(taskEnt.getDueDate());
        return taskResponse;
    }

    public Task updateTask(Task existingTask, TaskDTO updatedTaskDTO){
        if (!Objects.equals(updatedTaskDTO.getTitle(), existingTask.getTitle())) {
            existingTask.setTitle(updatedTaskDTO.getTitle());
        }
        if (!Objects.equals(updatedTaskDTO.getDescription(), existingTask.getDescription())) {
            existingTask.setDescription(updatedTaskDTO.getDescription());
        }
        if (!Objects.equals(updatedTaskDTO.isActive(), existingTask.isActive())) {
            existingTask.setActive(updatedTaskDTO.isActive());
        }
        if (!Objects.equals(updatedTaskDTO.getStatus(), existingTask.getStatus())) {
            existingTask.setStatus(updatedTaskDTO.getStatus());
        }
        if (!Objects.equals(updatedTaskDTO.getPriority(), existingTask.getPriority())) {
            existingTask.setPriority(updatedTaskDTO.getPriority());
        }
        if (!Objects.equals(updatedTaskDTO.getCreatedAt(), existingTask.getCreatedAt())) {
            existingTask.setCreatedAt(updatedTaskDTO.getCreatedAt());
        }
        if (!Objects.equals(updatedTaskDTO.getCreatedBy(), existingTask.getCreatedBy())) {
            existingTask.setCreatedBy(updatedTaskDTO.getCreatedBy());
        }
        if (!Objects.equals(updatedTaskDTO.getUpdatedAt(), existingTask.getUpdatedAt())) {
            existingTask.setUpdatedAt(updatedTaskDTO.getUpdatedAt());
        }
        if (!Objects.equals(updatedTaskDTO.getUpdatedBy(), existingTask.getUpdatedBy())) {
            existingTask.setUpdatedBy(updatedTaskDTO.getUpdatedBy());
        }
        if (!Objects.equals(updatedTaskDTO.getDueDate(), existingTask.getDueDate())) {
            existingTask.setDueDate(updatedTaskDTO.getDueDate());
        }

        return existingTask;
    }
}
