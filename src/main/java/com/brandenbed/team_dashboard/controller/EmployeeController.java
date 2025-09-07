package com.brandenbed.team_dashboard.controller;

import com.brandenbed.team_dashboard.model.Employee;
import com.brandenbed.team_dashboard.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/employees")
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;
    
    @GetMapping
    public String employees(Model model) {
//    	model.addAttribute("payment", new Payment());
        model.addAttribute("employees", employeeService.getAllEmployees());
        model.addAttribute("view", "employees");
        return "layout";
    }
    
    @GetMapping("/add")
    public String showAddEmployeeForm(Model model) {
//    	model.addAttribute("payment", new Payment());
//      model.addAttribute("employee", new Employee());
        model.addAttribute("view", "add-employee");
        return "layout";
    }
    
    @PostMapping("/add")
    public String addEmployee(@ModelAttribute Employee employee) {
        employeeService.saveEmployee(employee);
        return "redirect:/employees";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditEmployeeForm(@PathVariable Long id, Model model) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        if (employee.isPresent()) {
//        	model.addAttribute("payment", new Payment());
            model.addAttribute("employee", employee.get());
            model.addAttribute("view", "edit-employee");
            return "layout";
        }
        return "redirect:/employees";
    }
    
    @PostMapping("/edit/{id}")
    public String editEmployee(@PathVariable Long id, @ModelAttribute Employee employee) {
        employee.setId(id);
        employeeService.saveEmployee(employee);
        return "redirect:/employees";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employees";
    }
}