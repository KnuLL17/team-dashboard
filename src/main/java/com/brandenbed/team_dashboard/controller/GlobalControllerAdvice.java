package com.brandenbed.team_dashboard.controller;

import com.brandenbed.team_dashboard.model.Employee;
import com.brandenbed.team_dashboard.model.Payment;
import com.brandenbed.team_dashboard.model.Property;
import com.brandenbed.team_dashboard.model.Query;
import com.brandenbed.team_dashboard.model.Task;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {
	@ModelAttribute("payment")
	public Payment payment() {
		return new Payment();
	}

	@ModelAttribute("property")
	public Property property() {
		return new Property();
	}

	@ModelAttribute("query")
	public Query query() {
		return new Query();
	}

	@ModelAttribute("employee")
	public Employee employee() {
		return new Employee();
	}

	@ModelAttribute("task")
	public Task task() {
		return new Task();
	}
}
