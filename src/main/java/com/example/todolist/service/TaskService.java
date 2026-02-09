package com.example.todolist.service;

import com.example.todolist.entity.Task;
import com.example.todolist.entity.TaskDTO;
import com.example.todolist.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void saveAll(List<TaskDTO> tasks) {
        // DTO 리스트를 순회하며 Task 엔티티로 변환
        List<Task> taskList = new java.util.ArrayList<>();

        for (TaskDTO dto : tasks) {
            Task task = new Task();
            task.setTitle(dto.getTitle());
            task.setDescription(dto.getDescription());
            task.setPrityCd(Integer.parseInt(dto.getPrityCd()));
            task.setCategoryCd(Integer.parseInt(dto.getCategoryCd()));
            task.setLimitDate(LocalDate.parse(dto.getLimitDate()));

            taskList.add(task);
        }
        taskRepository.saveAll(taskList); // SQL: INSERT INTO ... 자동 실행
    }

    public List<Task> findAllTasks() {
        return taskRepository.findAll(); // SQL: SELECT * FROM ... 자동 실행
    }
}