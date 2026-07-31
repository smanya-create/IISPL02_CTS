package com.iispl.validation;

import java.util.List;

import com.iispl.exception.InvalidChequeException;
import com.iispl.model.Cheque;

public class DrawerNameValidationRule implements ValidationRule {

	@Override
	public void validate(Cheque cheque, List<Cheque> chequeList) throws InvalidChequeException {
		// TODO Auto-generated method stub
		if(cheque.getDrawerName()==null) {
			throw new InvalidChequeException(cheque.getChequeNumber()+"-Drawer Name cannot be null ");
		}
	}

}
