package com.workboard.backend.service;

import com.workboard.backend.dto.TaskRequest;
import com.workboard.backend.dto.TaskResponse;
import com.workboard.backend.entity.Task;
import com.workboard.backend.entity.User;
import com.workboard.backend.exception.TaskNotFoundException;
import com.workboard.backend.exception.UnauthorizedTaskAccessException;
import com.workboard.backend.repository.TaskRepository;
import com.workboard.backend.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {
    //dependencies

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskServiceImpl(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @Override
    public TaskResponse createTask(TaskRequest request){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User loggedInUser = (User) authentication.getPrincipal();

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setUser(loggedInUser);

        Task savedTask = taskRepository.save(task);

        return new TaskResponse(
                savedTask.getId(),
                savedTask.getTitle(),
                savedTask.getDescription(),
                savedTask.getStatus(),
                savedTask.getUser().getEmail()
        );

    }

    @Override
    public Page<TaskResponse> getAllTasks(int page, int size){
        return taskRepository.findAll(PageRequest.of(page, size))
                .map(task -> new TaskResponse(
                        task.getId(),
                        task.getTitle(),
                        task.getDescription(),
                        task.getStatus(),
                        task.getUser().getEmail()

                ));
    }
    @Override
    public TaskResponse updateTask(Long id, TaskRequest request){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User loggedInUser = (User) authentication.getPrincipal();

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));

        if (!task.getUser().getId().equals(loggedInUser.getId())) {
            throw new UnauthorizedTaskAccessException("You are not allowed to update this task");
        }

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());

        Task updatedTask = taskRepository.save(task);

        return new TaskResponse(
                updatedTask.getId(),
                updatedTask.getTitle(),
                updatedTask.getDescription(),
                updatedTask.getStatus(),
                updatedTask.getUser().getEmail()
        );



        }

    @Override
    public void deleteTask(Long id){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User loggedInUser = (User) authentication.getPrincipal();

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));

        if (!task.getUser().getId().equals(loggedInUser.getId())) {
            throw new UnauthorizedTaskAccessException("You are not allowed to delete this task");
        }

        taskRepository.delete(task);
    }

    @Override
    public Page<TaskResponse> getMyTasks(int page, int size){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User loggedInUser = (User) authentication.getPrincipal();

        return taskRepository.findByUserId(loggedInUser.getId(), PageRequest.of( page, size))
                .map(task -> new TaskResponse(
                        task.getId(),
                        task.getTitle(),
                        task.getDescription(),
                        task.getStatus(),
                        task.getUser().getEmail()
                ));
    }

}
