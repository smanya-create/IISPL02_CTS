package com.iispl.validation;

import java.time.LocalDate;
import java.util.List;

import com.iispl.exception.InvalidChequeException;
import com.iispl.model.Cheque;

public class PresentedDateValidationRule implements ValidationRule {

	@Override
	public void validate(Cheque cheque, List<Cheque> chequeList) throws InvalidChequeException {
		// TODO Auto-generated method stub
		if(cheque.getPresentedDate().isBefore(cheque.getChequeDate())) {
			throw new InvalidChequeException(cheque.getChequeNumber()+"=Presented date cannot be before cheque date.");
		}
		
		
		

	}

}
