package com.brandenbed.team_dashboard.controller;

import com.brandenbed.team_dashboard.model.Query;
import com.brandenbed.team_dashboard.service.QueryService;
import com.brandenbed.team_dashboard.service.TenantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/queries")
public class QueryController {
    
    @Autowired
    private QueryService queryService;
    
    @Autowired
    private TenantService tenantService;
    
    
    
    @GetMapping
    public String queries(Model model) {
//    	model.addAttribute("payment", new Payment());
        model.addAttribute("queries", queryService.getAllQueries());
        model.addAttribute("view", "queries");
        return "layout";
    }
    
    @GetMapping("/add")
    public String showAddQueryForm(Model model) {
//      model.addAttribute("query", new Query());
//    	model.addAttribute("payment", new Payment());
        model.addAttribute("tenants", tenantService.getAllTenants());
        model.addAttribute("view", "add-query");
        return "layout";
    }
    
    @PostMapping("/add")
    public String addQuery(@ModelAttribute Query query) {
        queryService.saveQuery(query);
        return "redirect:/queries";
    }
    
    @GetMapping("/update-status/{id}")
    public String updateQueryStatus(@PathVariable Long id, @RequestParam String status) {
        Optional<Query> queryOpt = queryService.getQueryById(id);
        if (queryOpt.isPresent()) {
            Query query = queryOpt.get();
            query.setStatus(status);
            queryService.saveQuery(query);
        }
        return "redirect:/queries";
    }
}