package com.workboard.backend.repository;

import com.workboard.backend.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository  extends JpaRepository<Task, Long> {

    List<Task> findByUserId(Long userId);
    Page<Task> findAll(Pageable pageable);
    Page<Task> findByUserId(Long userId, Pageable pageable);
}
