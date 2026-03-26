package com.workboard.backend.service;

import com.workboard.backend.dto.TaskRequest;
import com.workboard.backend.dto.TaskResponse;
import org.springframework.data.domain.Page;


import java.util.List;

public interface TaskService {
    TaskResponse createTask(TaskRequest request);

    Page<TaskResponse> getMyTasks(int page, int size);

    Page<TaskResponse> getAllTasks(int page, int size);

    TaskResponse updateTask(Long id, TaskRequest request);

    void deleteTask(Long id);


}
