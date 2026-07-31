package com.iispl.validation;

import java.util.List;

import com.iispl.exception.InvalidChequeException;
import com.iispl.model.Cheque;

public interface ValidationRule {
	void validate(Cheque cheque,List<Cheque> chequeList) throws InvalidChequeException;

}
