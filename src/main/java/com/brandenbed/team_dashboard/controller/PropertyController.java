package com.brandenbed.team_dashboard.controller;

import com.brandenbed.team_dashboard.model.Property;
import com.brandenbed.team_dashboard.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/properties")
public class PropertyController {

    @Autowired
    private PropertyService propertyService;

    

    @GetMapping
    public String properties(Model model) {
        
//        model.addAttribute("payment", new Payment());
        
        model.addAttribute("properties", propertyService.getAllProperties());
        model.addAttribute("view", "properties");
        return "layout";
    }

    @GetMapping("/add")
    public String showAddPropertyForm(Model model) {
       
    	
//        model.addAttribute("payment", new Payment());
        
        model.addAttribute("view", "add-property");
        return "layout";
    }

    @PostMapping("/add")
    public String addProperty(@ModelAttribute Property property) {
        propertyService.saveProperty(property);
        return "redirect:/properties";
    }

    @GetMapping("/edit/{id}")
    public String showEditPropertyForm(@PathVariable Long id, Model model) {
        
//        model.addAttribute("payment", new Payment());
//        
        Optional<Property> property = propertyService.getPropertyById(id);
        if (property.isPresent()) {
            model.addAttribute("property", property.get());
            model.addAttribute("view", "edit-property");
            return "layout";
        }
        return "redirect:/properties";
    }

    @PostMapping("/edit/{id}")
    public String editProperty(@PathVariable Long id, @ModelAttribute Property property) {
        property.setId(id);
        propertyService.saveProperty(property);
        return "redirect:/properties";
    }

    @GetMapping("/delete/{id}")
    public String deleteProperty(@PathVariable Long id) {
        propertyService.deleteProperty(id);
        return "redirect:/properties";
    }
}