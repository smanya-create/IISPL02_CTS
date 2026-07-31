package com.iispl.validation;

import java.util.List;

import com.iispl.exception.InvalidChequeException;
import com.iispl.model.Cheque;

public class PriorityValidationRule implements ValidationRule {

	@Override
	public void validate(Cheque cheque, List<Cheque> chequeList) throws InvalidChequeException {
		// TODO Auto-generated method stub
		if(cheque.getPriority() == null) {
			throw new InvalidChequeException(cheque.getChequeNumber()+"Cheque Priority is Mandatory");
		}
		 
	}
	

}
