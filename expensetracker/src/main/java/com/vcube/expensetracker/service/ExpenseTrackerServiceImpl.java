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
		return expenseTrackerRepo.save(expenseTracker);//Insertation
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
	public List<ExpenseTracker> getExpense(String category) {
		return expenseTrackerRepo.findByCategory(category);
	}

	@Override
	public ExpenseTracker updateExpanse(ExpenseTracker expenseTracker, Long expenseId) {
		
		ExpenseTracker	dbExpenseTracker = getExpense(expenseId);
		dbExpenseTracker.setAmount(expenseTracker.getAmount());
		dbExpenseTracker.setCategory(expenseTracker.getCategory());
		dbExpenseTracker.setDescription(expenseTracker.getDescription());
		dbExpenseTracker.setExpenseDate(expenseTracker.getExpenseDate());
		dbExpenseTracker.setLocation(expenseTracker.getLocation());
		dbExpenseTracker.setMerchantName(expenseTracker.getMerchantName());
		dbExpenseTracker.setPaymentmode(expenseTracker.getPaymentmode());
		dbExpenseTracker.setTitle(expenseTracker.getTitle());
		return expenseTrackerRepo.save(dbExpenseTracker);
	}

	@Override
	public void deleteExpense(Long expenseId) {
		expenseTrackerRepo.deleteById(expenseId);
		
	}

	

	
}
