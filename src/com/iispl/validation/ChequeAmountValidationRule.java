package com.iispl.validation;

import java.math.BigDecimal;
import java.util.List;

import com.iispl.exception.InvalidChequeException;
import com.iispl.model.Cheque;

public class ChequeAmountValidationRule implements ValidationRule {

	@Override
	public void validate(Cheque cheque, List<Cheque> chequeList) throws InvalidChequeException {
		
		if(cheque.getChequeAmount()==null )
		{
			throw new InvalidChequeException(cheque.getChequeNumber()
					+" Cheque number cannot be null ");
		}
		if(cheque.getChequeAmount().equals(BigDecimal.ZERO))
		{
			throw new InvalidChequeException(cheque.getChequeNumber()
					+" Cheque number cannot be  zero ");
		}
		if(cheque.getChequeAmount().compareTo(BigDecimal.ZERO)<0)
		{
			throw new InvalidChequeException(cheque.getChequeNumber()
					+" Cheque number cannot be  negative");
		}


	}

}
