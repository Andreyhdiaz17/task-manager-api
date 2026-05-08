package com.donovan.taskmanager.service;

import com.donovan.taskmanager.dto.TaskRequestDTO;
import com.donovan.taskmanager.dto.TaskResponseDTO;
import com.donovan.taskmanager.model.enums.TaskStatus;
import java.util.List;

public interface TaskService {
    TaskResponseDTO createTask(TaskRequestDTO request);
    List<TaskResponseDTO> getAllTasks();
    List<TaskResponseDTO> getTasksByStatus(TaskStatus status);
    TaskResponseDTO getTaskById(Long id);
    TaskResponseDTO updateTask(Long id, TaskRequestDTO request);
    void deleteTask(Long id);
}