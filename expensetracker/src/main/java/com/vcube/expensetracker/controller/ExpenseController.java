package com.vcube.expensetracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.expensetracker.model.ExpenseTracker;
import com.vcube.expensetracker.service.ExpenseTrackerService;


//Creating Mapping
//http://localhost:9999/expense/hello/getExpenses
@RestController
@RequestMapping("/expense")
public class ExpenseController {

	@Autowired
	ExpenseTrackerService expenseTrackerService;
	
	@GetMapping("/getExpenses")
	List<ExpenseTracker> getAllExpenses(){
		return expenseTrackerService.getAllExpense();
	}
	
	//http://localhost:9999/expense/getExpense/5
	@GetMapping("getExpense/{id}")
	ExpenseTracker getExpense(@PathVariable Long expenseId){
		return expenseTrackerService.getExpense(expenseId);
	}
	
	
	@GetMapping("/hello")
	String hello123() {
		return "Spring boot is more simple the core java";
	}
	@PostMapping
	ExpenseTracker createExpence(@RequestBody ExpenseTracker expenseTracker) {
	return expenseTrackerService.createExpense(expenseTracker);
	
	
	}
}
