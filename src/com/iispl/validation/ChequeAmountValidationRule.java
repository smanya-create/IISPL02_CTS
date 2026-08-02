package com.iispl.validation;

import java.math.BigDecimal;
import java.util.List;

import com.iispl.exception.InvalidChequeException;
import com.iispl.model.Cheque;

public class ChequeAmountValidationRule implements ValidationRule {

	@Override
	public void validate(Cheque cheque) throws InvalidChequeException {
		
		if(cheque.getChequeAmount()==null)
			throw new InvalidChequeException(cheque.getChequeNumber()+" =cheque amount cannot be null");
		if(cheque.getChequeAmount().equals(BigDecimal.ZERO))
			throw new InvalidChequeException(cheque.getChequeNumber()+" =cheque amount cannot be zero");
		if(cheque.getChequeAmount().compareTo(BigDecimal.ZERO)<0)
			throw new InvalidChequeException(cheque.getChequeNumber()+" =cheque amount cannot be negative");
	}

}
