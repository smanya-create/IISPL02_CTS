package com.iispl.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.iispl.exception.DuplicateChequeException;
import com.iispl.exception.InvalidChequeException;
import com.iispl.model.Cheque;
import com.iispl.repository.ChequeRepository;
import com.iispl.validation.ChequeValidator;

public class ChequeServiceImpl implements ChequeService{
	//method to add cheques after validating
	 @Override
	    public void addCheque(Cheque cheque) {
		 try {
			 for(Cheque chequeobj:ChequeRepository.getChequeList()) {
				 if(chequeobj.getChequeNumber().equalsIgnoreCase(cheque.getChequeNumber())) {
					 throw new DuplicateChequeException(cheque.getChequeNumber()+"ChequeNumber cannot be duplicate");
				 }
			 }
			 ChequeValidator.validate(cheque);
			 ChequeRepository.addCheque(cheque);
		 }
		 catch(InvalidChequeException|DuplicateChequeException e) {
			 System.out.println(e.getMessage());
		 }	       
	    }
//returns all the cheques
	    @Override
	    public List<Cheque> getAllCheques() {

	        return ChequeRepository.getSampleCheques();

	    }
//sorts cheques by cheque number
	    @Override
	    public void sortByChequeNumber(List<Cheque> chequeList) {
	    	Collections.sort(chequeList);

	       

	    }
	  //sorts cheques by cheque amount ascending
	    @Override
	    public void sortByAmountAscending(List<Cheque> chequeList) {

	       Collections.sort(chequeList, (c1,c2)->
	    	   c1.getChequeAmount().compareTo(c2.getChequeAmount())
	       );

	    }
	  //sorts cheques by cheque amount descending
	    @Override
	    public void sortByAmountDescending(List<Cheque> chequeList) {

	    	Collections.sort(chequeList, (c1,c2)->
	    	   c2.getChequeAmount().compareTo(c1.getChequeAmount())
	       );

	    }
	  //sorts cheques by cheque date 
	    @Override
	    public void sortByChequeDate(List<Cheque> chequeList) {
	    
	    	
	    	Collections.sort(chequeList, (o1, o2) -> o1.getChequeDate().compareTo(o2.getChequeDate()));

	    }
	  //sorts cheques by bank and amount
	    @Override
	    public void sortByBankAndAmount(List<Cheque> chequeList) {
	    	
	    	   Collections.sort(chequeList, (o1, o2) -> {
	    	        int bankCompare = o1.getPresentingBank().compareTo(o2.getPresentingBank());

	    	        if (bankCompare != 0) {
	    	            return bankCompare;
	    	        }

	    	        return o1.getChequeAmount().compareTo(o2.getChequeAmount());
	    	    });
	      

	    }
	    //sorts cheques by priority and status
	    @Override
	    public void sortByPriorityAndStatus(List<Cheque> chequeList) {
	    	chequeList.sort((c1,c2)->{
	    		
	    		int priority=c1.getPriority().compareTo(c2.getPriority());
	    		if(priority!=0) {
	    			return priority;
	    		}
	    		
	    		return c1.getStatus().compareTo(c2.getStatus());
	    	});
	    	

	       

	    }
//gets high value cheques
	    @Override
	    public List<Cheque> getHighValueCheques(List<Cheque> chequeList) {
            List<Cheque> highValueCheque=new ArrayList<>();
	    	
	    	for(Cheque cheque:chequeList) {
	    		if(cheque.getChequeAmount().compareTo(new BigDecimal("200000"))>0) {
	    			highValueCheque.add(cheque);
	    		}
	    	}
	    	highValueCheque.sort((c1,c2)->
	    		c2.getChequeAmount().compareTo(c1.getChequeAmount())
	    	);

	    	
	      
	     return highValueCheque;

	    }
		@Override
		public void sortByClearingZoneAndAmount(List<Cheque> chequeList) {
			
			 chequeList.sort((c1, c2) -> {

			        int zone = c1.getClearZone().compareTo(c2.getClearZone());

			        if (zone != 0) {
			            return zone;
			        }

			        return c2.getChequeAmount().compareTo(c1.getChequeAmount());
			    });
			
		}

}
