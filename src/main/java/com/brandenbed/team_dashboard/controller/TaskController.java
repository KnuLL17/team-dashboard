package com.brandenbed.team_dashboard.controller;

import com.brandenbed.team_dashboard.model.Task;
import com.brandenbed.team_dashboard.service.EmployeeService;
import com.brandenbed.team_dashboard.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    
    @Autowired
    private TaskService taskService;
    
    @Autowired
    private EmployeeService employeeService;
    
    @GetMapping
    public String tasks(Model model) {
//    	model.addAttribute("payment", new Payment());
        model.addAttribute("tasks", taskService.getAllTasks());
        model.addAttribute("view", "tasks");
        return "layout";
    }
    
    @GetMapping("/add")
    public String showAddTaskForm(Model model) {
//    	model.addAttribute("payment", new Payment());
        model.addAttribute("task", new Task());
        model.addAttribute("employees", employeeService.getAllEmployees());
        model.addAttribute("view", "add-task");
        return "layout";
    }
    
    @PostMapping("/add")
    public String addTask(@ModelAttribute Task task) {
        taskService.saveTask(task);
        return "redirect:/tasks";
    }
    
    @GetMapping("/update-status/{id}")
    public String updateTaskStatus(@PathVariable Long id, @RequestParam String status) {
        Optional<Task> taskOpt = taskService.getTaskById(id);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.setStatus(status);
            taskService.saveTask(task);
        }
        return "redirect:/tasks";
    }
}