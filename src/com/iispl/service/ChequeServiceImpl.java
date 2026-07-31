package com.iispl.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.iispl.exception.InvalidChequeException;
import com.iispl.model.Cheque;
import com.iispl.repository.ChequeRepository;
import com.iispl.validation.ChequeValidator;

public class ChequeServiceImpl implements ChequeService{
	 @Override
	    public void addCheque(Cheque cheque) {
		 try {
			 ChequeValidator.validate(cheque, ChequeRepository.getChequeList());
			 ChequeRepository.addCheque(cheque);
		 }
		 catch(InvalidChequeException e) {
			 System.out.println(e.getMessage());
		 }	       
	    }

	    @Override
	    public List<Cheque> getAllCheques() {

	        return null;

	    }

	    @Override
	    public void sortByChequeNumber() {

	       

	    }

	    @Override
	    public void sortByAmountAscending() {

	       

	    }

	    @Override
	    public void sortByAmountDescending() {

	        

	    }

	    @Override
	    public void sortByChequeDate() {

	        

	    }

	    @Override
	    public void sortByBankAndAmount() {

	      

	    }

	    @Override
	    public void sortByPriorityAndStatus() {
	    	ChequeRepository.getChequeList().sort((c1,c2)->{
	    		
	    		int priority=c1.getPriority().compareTo(c2.getPriority());
	    		if(priority!=0) {
	    			return priority;
	    		}
	    		
	    		return c1.getStatus().compareTo(c2.getStatus());
	    	});
	    	

	       

	    }

	    @Override
	    public List<Cheque> getHighValueCheques() {
	    	
	      
	        return null;

	    }

}
