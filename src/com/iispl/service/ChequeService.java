package com.iispl.service;

import java.util.List;

import com.iispl.model.Cheque;

public interface ChequeService {

	void addCheque(Cheque cheque);
	List<Cheque> getAllCheques();

    void sortByChequeNumber();

    void sortByAmountAscending();

    void sortByAmountDescending();

    void sortByChequeDate();

    void sortByBankAndAmount();

    void sortByPriorityAndStatus();

    List<Cheque> getHighValueCheques();

}
