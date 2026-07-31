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

	        

	    }

	    @Override
	    public void sortByBankAndAmount() {

	      

	    }

	    @Override
	    public void sortByPriorityAndStatus() {

	       

	    }

	    @Override
	    public List<Cheque> getHighValueCheques() {

	      
	        return null;

	    }

}
