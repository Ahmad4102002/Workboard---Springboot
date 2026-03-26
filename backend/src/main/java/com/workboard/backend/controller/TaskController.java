package com.workboard.backend.controller;

import com.workboard.backend.dto.TaskRequest;
import com.workboard.backend.dto.TaskResponse;
import com.workboard.backend.service.TaskService;
import com.workboard.backend.service.TaskServiceImpl;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskservice){
        this.taskService = taskservice;
    }

    //CREATE TASK
    @PostMapping
    public TaskResponse createTask(@Valid @RequestBody TaskRequest request){
        return taskService.createTask(request);
    }

    //GET ALL TASKS
    @GetMapping
    public Page<TaskResponse> getAllTasks(@RequestParam(defaultValue = "0") int page,
                                          @RequestParam(defaultValue = "5") int size){
        return taskService.getAllTasks(page, size);
    }

    @PutMapping("/{id}")
    public TaskResponse updateTask(@PathVariable Long id,
                                   @Valid @RequestBody TaskRequest request ){
        return taskService.updateTask(id, request);

    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return "Task deleted successfully";
    }

    @GetMapping("/my")
    public Page<TaskResponse> getMyTasks(
            @RequestParam(defaultValue= "0") int page,
            @RequestParam(defaultValue = "5") int size){
        return taskService.getMyTasks(page, size);
    }
}
