package com.vcube.expensetracker.service;

import java.util.List;

import com.vcube.expensetracker.model.ExpenseTracker;

//interface tells what to do 
public interface ExpenseTrackerService {
	
	
	//create a expense
   public abstract ExpenseTracker createExpense(ExpenseTracker expenseTracker);
	
	// read the all expenses
   public abstract List<ExpenseTracker> getAllExpense();
	
	// read the expense by ID
   public abstract ExpenseTracker getExpense(Long expenseId);
	
	// read the expense by category
   public abstract List<ExpenseTracker> getExpense(String category);
	
	//update expense
   public abstract ExpenseTracker updateExpanse(ExpenseTracker expenseTracker,Long expenseId);
	
	//delete expense
   public abstract void deleteExpense(Long expenseId);
   
}
