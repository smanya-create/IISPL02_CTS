package com.iispl.main;

import java.util.List;
import java.util.Scanner;

import com.iispl.model.Cheque;
import com.iispl.repository.ChequeRepository;
import com.iispl.service.ChequeService;
import com.iispl.service.ChequeServiceImpl;
import com.iispl.service.ChequeStatistics;
import com.iispl.service.ChequeStatisticsImpl;

public class ChequeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        ChequeService service = new ChequeServiceImpl();
        ChequeStatistics statisticsService = new ChequeStatisticsImpl();

        // Load sample cheques through validation
        for (Cheque cheque : ChequeRepository.getSampleCheques()) {
            service.addCheque(cheque);
        }
        List<Cheque> validatedChequeList=ChequeRepository.getChequeList();
        
        int choice;
        
        do {
        	
        	 System.out.println("\n========== APPLICATION MENU ==========");
             System.out.println("1. Display all Cheques");
             System.out.println("2. Sort by Cheque Number");
             System.out.println("3. Sort by Cheque Amount (Ascending)");
             System.out.println("4. Sort by Cheque Amount (Descending)");
             System.out.println("5. Sort by Cheque Date");
             System.out.println("6. Sort by Presenting Bank and Amount");
             System.out.println("7. Sort by Priority and Status");
             System.out.println("8. Display High Value Cheques");
             System.out.println("9. Cheque Statistics");
             System.out.print("Enter your choice : ");
             
             choice = sc.nextInt();
             
             switch(choice) {
             
             case 1:
            	 service.getAllCheques().forEach(System.out::println);
            	 break;
            	 
             case 2:

            	 service.sortByChequeNumber(validatedChequeList);
            	 validatedChequeList.forEach(System.out::println);

            	 break;
            	 
             case 3:
            	 service.sortByAmountAscending(validatedChequeList);
            	 validatedChequeList.forEach(System.out::println);
            	 break;
            	 
             case 4:
            	 service.sortByAmountDescending(validatedChequeList);
            	 validatedChequeList.forEach(System.out::println);
            	 break;
            	 
             case 5:
            	 service.sortByChequeDate(validatedChequeList);
            	 validatedChequeList.forEach(System.out::println);
            	 break;
            	 
             case 6:
            	 service.sortByBankAndAmount(validatedChequeList);
            	 validatedChequeList.forEach(System.out::println);            	
            	 break;
            	 
             case 7:
            	 service.sortByPriorityAndStatus(validatedChequeList);
            	 validatedChequeList.forEach(System.out::println);
            	 break;
            	 
             case 8:
            	 service.getHighValueCheques(validatedChequeList).forEach(System.out::println);
            	 break;
            	 
             case 9:
            	 statisticsService.displayStatistics(validatedChequeList);
            	 break;
            	 
             case 10:System.out.println("ThankYou");
            	 
             default:
            	 System.out.println("Invalid choice..!");
             }

        }while(choice!=10);

        

	}

}
