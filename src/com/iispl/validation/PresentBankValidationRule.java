package com.iispl.validation;

import java.util.List;

import com.iispl.exception.InvalidChequeException;
import com.iispl.model.Cheque;

public class PresentBankValidationRule implements ValidationRule {

	@Override
	public void validate(Cheque cheque, List<Cheque> chequeList) throws InvalidChequeException {
		// TODO Auto-generated method stub
		if(cheque.getPresentingBank()==null||cheque.getPresentingBank().isBlank()) {
			throw new InvalidChequeException(cheque.getChequeNumber()+"=Presenting Bank Name Cannot be null or empty");
		}

    

	}

}
