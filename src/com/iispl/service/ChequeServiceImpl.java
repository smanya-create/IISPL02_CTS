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

	        return ChequeRepository.getSampleCheques();

	    }

	    @Override
	    public void sortByChequeNumber() {
	    	Collections.sort(ChequeRepository.getChequeList());

	       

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

	       

	    }

	    @Override
	    public List<Cheque> getHighValueCheques() {

	      
	        return null;

	    }

}
