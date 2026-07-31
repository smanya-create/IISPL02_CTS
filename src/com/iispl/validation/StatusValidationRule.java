package com.iispl.validation;

import java.util.List;

import com.iispl.enums.ChequeStatus;
import com.iispl.exception.InvalidChequeException;
import com.iispl.model.Cheque;

public class StatusValidationRule implements ValidationRule {

	@Override
	public void validate(Cheque cheque, List<Cheque> chequeList) throws InvalidChequeException {
		// TODO Auto-generated method stub
		if(cheque.getStatus()==null) {
			throw new InvalidChequeException(cheque.getChequeNumber()+"Cheque Status is Mandatory");
		}
		if(cheque.getStatus()==ChequeStatus.REJECTED) {
			throw new InvalidChequeException(cheque.getChequeNumber()+"Cheque Status is REJECTED");
		}
		 

	}

}
