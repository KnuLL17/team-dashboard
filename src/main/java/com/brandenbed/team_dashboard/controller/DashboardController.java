package com.brandenbed.team_dashboard.controller;

import com.brandenbed.team_dashboard.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private PropertyService propertyService;

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private QueryService queryService;

    @Autowired
    private TaskService taskService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
       
//        model.addAttribute("payment", new Payment());
        
       
        model.addAttribute("totalProperties", propertyService.getAllProperties().size());
        model.addAttribute("activeProperties", propertyService.getPropertiesByStatus("Active").size());
        model.addAttribute("pendingPayments", paymentService.getPaymentsByStatus("Pending").size());
        model.addAttribute("pendingQueries", queryService.getQueriesByStatus("Pending").size());
        model.addAttribute("pendingTasks", taskService.getTasksByStatus("Not Started").size());

        
        model.addAttribute("view", "dashboard");

        return "layout";
    }
}