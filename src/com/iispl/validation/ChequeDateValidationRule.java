package com.iispl.validation;

import java.time.LocalDate;
import java.util.List;

import com.iispl.exception.InvalidChequeException;
import com.iispl.model.Cheque;

public class ChequeDateValidationRule implements ValidationRule {

	@Override
	public void validate(Cheque cheque) throws InvalidChequeException {
		
		if(cheque.getChequeDate()==null)
			throw new InvalidChequeException(cheque.getChequeNumber()+" -cheque date cannot be null");
		if(cheque.getChequeDate().isAfter(LocalDate.now().plusMonths(1)))
			throw new InvalidChequeException(cheque.getChequeNumber()+" -cheque date cannot be in future");
	
	}

}
