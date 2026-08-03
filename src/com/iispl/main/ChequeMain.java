package com.iispl.main;

import java.util.List;
import java.util.Scanner;

import com.iispl.model.Cheque;
import com.iispl.repository.ChequeRepository;
import com.iispl.service.ChequeService;
import com.iispl.service.ChequeServiceImpl;
import com.iispl.service.ChequeStatistics;
import com.iispl.service.ChequeStatisticsImpl;
import com.iispl.util.DisplayUtil;

public class ChequeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        ChequeService service = new ChequeServiceImpl();
        ChequeStatistics statisticsService = new ChequeStatisticsImpl();

        // Load sample cheques through validation
        System.out.println("Loading sample cheques...\n");
        for (Cheque cheque : ChequeRepository.getSampleCheques()) {
            service.addCheque(cheque);
        }
        //list having the validated cheques
        List<Cheque> validatedChequeList=ChequeRepository.getChequeList();
        
        int choice;
        
        do {
        	//displays the menu
        	DisplayUtil.displayMenu();
             
             choice = sc.nextInt();
             
             switch(choice) {
             
             case 1:
            	 DisplayUtil.displayCheques(service.getAllCheques());
            	 break;
            	 
             case 2:

            	 service.sortByChequeNumber(validatedChequeList);
            	 DisplayUtil.displayCheques(validatedChequeList);

            	 break;
            	 
             case 3:
            	 service.sortByAmountAscending(validatedChequeList);
            	 DisplayUtil.displayCheques(validatedChequeList);
            	 break;
            	 
             case 4:
            	 service.sortByAmountDescending(validatedChequeList);
            	 DisplayUtil.displayCheques(validatedChequeList);
            	 break;
            	 
             case 5:
            	 service.sortByChequeDate(validatedChequeList);
            	 DisplayUtil.displayCheques(validatedChequeList);
            	 break;
            	 
             case 6:
            	 service.sortByBankAndAmount(validatedChequeList);
            	 DisplayUtil.displayCheques(validatedChequeList);           	
            	 break;
            	 
             case 7:
            	 service.sortByPriorityAndStatus(validatedChequeList);
            	 DisplayUtil.displayCheques(validatedChequeList);
            	 break;
            	 
             case 8:
            	 DisplayUtil.displayCheques(service.getHighValueCheques(validatedChequeList));
            	 break;
            	 
             case 9:
            	 statisticsService.displayStatistics(validatedChequeList);
            	 break;
            	 
             case 10:
            	 service.sortByClearingZoneAndAmount(validatedChequeList);
            	 DisplayUtil.displayCheques(validatedChequeList);
            	 break;
            	 
             case 11:System.out.println("ThankYou");
             break;
            	 
             default:
            	 System.out.println("Invalid choice..!");
             }

        }while(choice!=10);

        

	}

}
