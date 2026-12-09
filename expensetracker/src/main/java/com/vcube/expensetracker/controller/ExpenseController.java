package com.vcube.expensetracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.expensetracker.model.ExpenseTracker;
import com.vcube.expensetracker.service.ExpenseTrackerService;


//Creating Mapping
//http://localhost:9999/expense/hello
//http://localhost:9999/expense/getExpenses
@RestController
@RequestMapping("/expense")
public class ExpenseController {

	@Autowired
	ExpenseTrackerService expenseTrackerService;
	
	@PutMapping("/update/{expenseId}")
	ExpenseTracker  updateExpense(@PathVariable Long expenseId,@RequestBody ExpenseTracker expenseTracker) {
		return expenseTrackerService.updateExpanse(expenseTracker, expenseId);
	}
	
	
	@DeleteMapping("/del/{expenseId}")
	public String deleteExpense(@PathVariable Long expenseId){
		expenseTrackerService.deleteExpense(expenseId);
		return "Expense with ID "+ expenseId +"Delete Successfully";
	}
	
	@GetMapping("/getExpenses")
	List<ExpenseTracker> getAllExpenses(){
		return expenseTrackerService.getAllExpense();
	}
	
	//http://localhost:9999/expense/getExpense/5
	@GetMapping("getExpense/{expenseId}")
	ExpenseTracker getExpense(@PathVariable Long expenseId){
		return expenseTrackerService.getExpense(expenseId);
	}
	//http://localhost:9999/expense/cat/getExpense/5
		@GetMapping("getExpense/cat/{category}")
		List<ExpenseTracker> getExpense(@PathVariable String category){
			return expenseTrackerService.getExpense(category);
		}
	
	@GetMapping("/hello")
	String hello123() {
		return "Spring boot is more simple the core java";
	}
	@PostMapping("/create")
	ExpenseTracker createExpence(@RequestBody ExpenseTracker expenseTracker) {
	return expenseTrackerService.createExpense(expenseTracker);
	
	
	}
}
