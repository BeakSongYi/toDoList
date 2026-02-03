package com.example.todolist.controller;

import com.example.todolist.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.todolist.entity.Task;

import java.util.List;

@Controller
public class TaskController {

  private final TaskService taskService;

  public TaskController(TaskService taskService){
    this.taskService = taskService;
  }

  /* 두투 리스트 메인 화면을 호출한다. */
  @RequestMapping("/taskMain")
  public String taskMain(Model model) {

    // 1. 서비스에게 일 시키기 (DB에서 리스트 가져오기)
    List<Task> taskList = taskService.findAllTasks();

    // 2. 가져온 리스트를 화면(HTML)으로 던져주기
    model.addAttribute("taskList", taskList);

    return "taskMain.html";
  }



}
