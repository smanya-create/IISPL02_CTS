package com.iispl.validation;

import java.util.ArrayList;
import java.util.List;

import com.iispl.exception.InvalidChequeException;
import com.iispl.model.Cheque;

public class ChequeValidator {
	 private static List<ValidationRule> rules = new ArrayList<>();
//different rules are added to the list
	    static {
	        rules.add(new ChequeNumberValidationRule());
	        rules.add(new DrawerNameValidationRule());
	        rules.add(new PresentBankValidationRule());
	        rules.add(new ChequeAmountValidationRule());
	        rules.add(new ChequeDateValidationRule());
	        rules.add(new PresentedDateValidationRule());
	        rules.add(new PriorityValidationRule());
	        rules.add(new StatusValidationRule());
	    }
//cheque goes through each validation
	    public static void validate(Cheque cheque)
	            throws InvalidChequeException {

	        for (ValidationRule rule : rules) {
	            rule.validate(cheque);
	        }
	    }
	    
}
