package com.iispl.util;

import java.util.List;

import com.iispl.model.Cheque;
//class assigned to display the menu and cheques in a formatted manner
public class DisplayUtil {
	public static void displayMenu() {
		 System.out.println("=========================================================");
	        System.out.println("           CTS CHEQUE PROCESSING SYSTEM");
	        System.out.println("=========================================================");
	        System.out.println("1. Display All Cheques");
	        System.out.println("2. Sort by Cheque Number");
	        System.out.println("3. Sort by Cheque Amount (Ascending)");
	        System.out.println("4. Sort by Cheque Amount (Descending)");
	        System.out.println("5. Sort by Cheque Date");
	        System.out.println("6. Sort by Presenting Bank and Amount");
	        System.out.println("7. Sort by Priority and Status");
	        System.out.println("8. Display High Value Cheques");
	        System.out.println("9. Cheque Statistics");
	        System.out.println("10. Sort by Clearing Zone and Amount");
	        System.out.println("11. Exit");
	        System.out.println("=========================================================");
	        System.out.print("Enter your choice : ");
	}
	public static void displayCheques(List<Cheque> cheques) {

	    System.out.println();
	    System.out.println("================================================================================================================================================");

	    System.out.printf("%-12s %-20s %-18s %-12s %-15s %-17s %-10s %-20s %-20s%n",
	            "Cheque No","Drawer Name","Bank","Amount","Cheque Date","Presented Date","Priority","Status","Clearing Zone");
	    System.out.println("================================================================================================================================================");
	    for (Cheque cheque : cheques) {
	        System.out.println(cheque);
	    }
	    System.out.println("================================================================================================================================================");
	    System.out.println("Total Cheques : " + cheques.size());
	}
		
	}


