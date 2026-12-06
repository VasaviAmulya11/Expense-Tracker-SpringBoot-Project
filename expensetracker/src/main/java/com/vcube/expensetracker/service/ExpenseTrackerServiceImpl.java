package com.vcube.expensetracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.expensetracker.model.ExpenseTracker;
import com.vcube.expensetracker.repo.ExpenseTrackerRepo;


//Implementing Business logics in service layer
@Service
public class ExpenseTrackerServiceImpl implements ExpenseTrackerService {

	@Autowired
	ExpenseTrackerRepo expenseTrackerRepo;
	
	@Override
	public ExpenseTracker createExpense(ExpenseTracker expenseTracker) {
		return expenseTrackerRepo.save(expenseTracker);//creating the data
	}

	@Override
	public List<ExpenseTracker> getAllExpense() {
		return expenseTrackerRepo.findAll() ;//reading all the rows
	}

	@Override
	public ExpenseTracker getExpense(Long expenseId) {
		return expenseTrackerRepo.findById(expenseId).get();//read the expense based on id
	}

	@Override
	public ExpenseTracker getExpense(String category) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ExpenseTracker updateExpanse(ExpenseTracker expenseTracker, Long expenseId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteExpense(Long expenseId) {
		// TODO Auto-generated method stub
		
	}

	

	
}
