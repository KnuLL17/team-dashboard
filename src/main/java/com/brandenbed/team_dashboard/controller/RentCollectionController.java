
package com.brandenbed.team_dashboard.controller;

import com.brandenbed.team_dashboard.model.Payment;
import com.brandenbed.team_dashboard.model.Property;
import com.brandenbed.team_dashboard.model.Tenant;
import com.brandenbed.team_dashboard.service.PaymentService;
import com.brandenbed.team_dashboard.service.PropertyService;
import com.brandenbed.team_dashboard.service.TenantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/rent")
public class RentCollectionController {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private PropertyService propertyService;

    @Autowired
    private TenantService tenantService;

    @GetMapping("/collection")
    public String rentCollectionForm(Model model) {
        
//        Payment payment = new Payment();
//        model.addAttribute("payment", payment);
        
        
        model.addAttribute("properties", propertyService.getAllProperties());
        model.addAttribute("tenants", tenantService.getAllTenants());
        model.addAttribute("view", "rent-collection");
        
        
        return "layout";
    }

    @PostMapping("/submit")
    public String submitPayment(@ModelAttribute("payment") Payment payment, 
                              BindingResult result, Model model) {
        
        // Handle validation errors
        if (result.hasErrors()) {
            System.out.println("Validation errors: " + result.getAllErrors());
            // Re-add required attributes for form display
            model.addAttribute("properties", propertyService.getAllProperties());
            model.addAttribute("tenants", tenantService.getAllTenants());
            model.addAttribute("view", "rent-collection");
            return "layout";
        }
        
        // Your existing logic
        if (payment.getPropertyId() != null) {
            Optional<Property> prop = propertyService.getPropertyById(payment.getPropertyId());
            prop.ifPresent(payment::setProperty);
        }
        if (payment.getTenantId() != null) {
            Optional<Tenant> ten = tenantService.getTenantById(payment.getTenantId());
            ten.ifPresent(payment::setTenant);
        }

        paymentService.savePayment(payment);
        return "redirect:/rent/history";
    }

    @GetMapping("/history")
    public String paymentHistory(Model model) {
        model.addAttribute("payments", paymentService.getAllPayments());
        model.addAttribute("view", "payment-history");
        return "layout";
    }

    @GetMapping("/review/{id}")
    public String reviewPayment(@PathVariable Long id, Model model) {
        Optional<Payment> payment = paymentService.getPaymentById(id);
        if (payment.isPresent()) {
            model.addAttribute("payment", payment.get());
            model.addAttribute("view", "review-payment");
            return "layout";
        }
        return "redirect:/rent/history";
    }

    @PostMapping("/update-status/{id}")
    public String updatePaymentStatus(@PathVariable Long id, @RequestParam String status) {
        Optional<Payment> paymentOpt = paymentService.getPaymentById(id);
        if (paymentOpt.isPresent()) {
            Payment payment = paymentOpt.get();
            payment.setStatus(status);
            paymentService.savePayment(payment);
        }
        return "redirect:/rent/history";
    }
    
    
}