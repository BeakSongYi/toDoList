package com.example.todolist.controller;

import com.example.todolist.entity.TaskDTO;
import com.example.todolist.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.todolist.entity.Task;

import java.util.List;

@Controller
@RequestMapping(value="/tasks")
public class TaskController {

  private final TaskService taskService;

  public TaskController(TaskService taskService){
    this.taskService = taskService;
  }

  /* 메인 화면을 호출한다. */
  @RequestMapping("/taskMain")
  public String taskMain(Model model) {

    // 1. 서비스에게 일 시키기 (DB에서 리스트 가져오기)
    List<Task> taskList = taskService.findAllTasks();

    // 2. 가져온 리스트를 화면(HTML)으로 던져주기
    model.addAttribute("taskList", taskList);

    return "taskMain.html";
  }
  /* task를 저장한다. */
  @PostMapping("/saveTasks")
  public   ResponseEntity<?> saveTasks(@RequestBody List<TaskDTO> tasks) {
    // tasks 리스트에 담긴 데이터들을 처리
    taskService.saveAll(tasks);
    return ResponseEntity.ok("Success");
  }

}
