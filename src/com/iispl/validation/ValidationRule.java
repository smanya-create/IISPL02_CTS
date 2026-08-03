package com.iispl.validation;

import java.util.List;

import com.iispl.exception.InvalidChequeException;
import com.iispl.model.Cheque;
//interface that maintains the contract between all the rules
public interface ValidationRule {
	void validate(Cheque cheque) throws InvalidChequeException;

}
