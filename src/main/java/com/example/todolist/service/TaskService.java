package com.example.todolist.service;

import com.example.todolist.entity.Task;
import com.example.todolist.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // 1. 할 일 저장하기 (Create)
    public void saveTask(Task task) {
        taskRepository.save(task); // SQL: INSERT INTO ... 자동 실행
    }

    // 2. 할 일 목록 가져오기 (Read)
    public List<Task> findAllTasks() {
        return taskRepository.findAll(); // SQL: SELECT * FROM ... 자동 실행
    }
}