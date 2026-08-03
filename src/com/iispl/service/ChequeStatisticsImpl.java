package com.iispl.service;

import java.math.BigDecimal;
import java.util.List;

import com.iispl.model.Cheque;
import com.iispl.repository.ChequeRepository;

public class ChequeStatisticsImpl implements ChequeStatistics {
//returns the overall cheque status
	@Override
	public void displayStatistics(List<Cheque> cheques) {
		// TODO Auto-generated method stub
		int totalCheques=ChequeRepository.getSampleCheques().size();
		BigDecimal totalAmount=BigDecimal.ZERO;
		BigDecimal highestAmount=BigDecimal.ZERO;
		int highValueCount=0;
		int highPriority = 0,lowPriority=0,normalPriority=0;
		int received = 0,validated = 0,accepted = 0,rejected=0,sentForClearing=0;
		
		for(Cheque cheque:cheques) {
			BigDecimal amount=cheque.getChequeAmount();
			totalAmount=totalAmount.add(amount);
			
			if(amount.compareTo(highestAmount)>0)
				highestAmount=amount;
			if(amount.compareTo(new BigDecimal("200000"))>0)
				highValueCount++;
			
			switch(cheque.getPriority()) {
			case HIGH:highPriority++;
			break;
			case NORMAL:normalPriority++;
			break;
			case LOW:lowPriority++;
			break;
			}
			switch(cheque.getStatus()) {
			case RECEIVED:received++;
			break;
			case VALIDATED:validated++;
			break;
			case ACCEPTED:accepted++;
			break;
			case REJECTED:rejected++;
			break;
			case SENT_FOR_CLEARING:sentForClearing++;
			break;
			}	
		}
		System.out.println("-----------CHEQUE STATISTICS---------");
		System.out.println("Total no of cheques: "+totalCheques);
		System.out.println("Total amount: "+totalAmount);
		System.out.println("Highest Amount: "+highestAmount);
		System.out.println("High Value Cheques:"+highValueCount);
		System.out.println("\nPriority Statistics");
		System.out.println("High Priority Cheques: "+highPriority);
		System.out.println("Normal Priority Cheques: "+normalPriority);
		System.out.println("Low Priority Cheques: "+lowPriority);
		System.out.println("\nStatus Statistics");
		System.out.println("Accepted Cheques: "+accepted);
		
		
	        
		

	}

}
