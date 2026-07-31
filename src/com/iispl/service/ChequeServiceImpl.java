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

	       Collections.sort(ChequeRepository.getChequeList(), (c1,c2)->
	    	   c1.getChequeAmount().compareTo(c2.getChequeAmount())
	       );

	    }

	    @Override
	    public void sortByAmountDescending() {

	    	Collections.sort(ChequeRepository.getChequeList(), (c1,c2)->
	    	   c2.getChequeAmount().compareTo(c1.getChequeAmount())
	       );

	    }

	    @Override
	    public void sortByChequeDate() {
	    
	    	List<Cheque> chequeList =ChequeRepository.getChequeList();
	    	Collections.sort(chequeList, (o1, o2) -> o1.getChequeDate().compareTo(o2.getChequeDate()));

	    }

	    @Override
	    public void sortByBankAndAmount() {
	    	List<Cheque> chequeList=ChequeRepository.getChequeList();
	    	   Collections.sort(chequeList, (o1, o2) -> {
	    	        int bankCompare = o1.getPresentingBank().compareTo(o2.getPresentingBank());

	    	        if (bankCompare != 0) {
	    	            return bankCompare;
	    	        }

	    	        return o1.getChequeAmount().compareTo(o2.getChequeAmount());
	    	    });
	      

	    }

	    @Override
	    public void sortByPriorityAndStatus() {

	       

	    }

	    @Override
	    public List<Cheque> getHighValueCheques() {

	      
	        return null;

	    }

}
