package com.iispl.main;

import java.util.Scanner;

import com.iispl.model.Cheque;
import com.iispl.repository.ChequeRepository;
import com.iispl.service.ChequeService;
import com.iispl.service.ChequeServiceImpl;

public class ChequeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        ChequeService service = new ChequeServiceImpl();

        // Load sample cheques through validation
        for (Cheque cheque : ChequeRepository.getSampleCheques()) {
            service.addCheque(cheque);
        }

        

	}

}
