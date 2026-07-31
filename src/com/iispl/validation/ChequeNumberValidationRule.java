package com.iispl.validation;

import java.util.List;

import com.iispl.exception.InvalidChequeException;
import com.iispl.model.Cheque;

public class ChequeNumberValidationRule implements ValidationRule {

	@Override
	public void validate(Cheque cheque, List<Cheque> chequeList) throws InvalidChequeException {
		// TODO Auto-generated method stub
		if(cheque.getChequeNumber()==null) {
			throw new InvalidChequeException(cheque.getChequeNumber()+"-Cheque Number Cannot be Null");
		}
		else if(!(cheque.getChequeNumber().startsWith("CHQ")&&cheque.getChequeNumber().length()<10)) {
			throw new InvalidChequeException(cheque.getChequeNumber()+"-Invalid Cheque Number");
		}

	}

}
