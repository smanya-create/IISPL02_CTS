package com.iispl.service;

import java.util.List;

import com.iispl.model.Cheque;

public interface ChequeService {

	void addCheque(Cheque cheque);
	List<Cheque> getAllCheques();

    void sortByChequeNumber(List<Cheque> chequeList);

    void sortByAmountAscending(List<Cheque> chequeList);

    void sortByAmountDescending(List<Cheque> chequeList);

    void sortByChequeDate(List<Cheque> chequeList);

    void sortByBankAndAmount(List<Cheque> chequeList);

    void sortByPriorityAndStatus(List<Cheque> chequeList);
     
    void sortByClearingZoneAndAmount(List<Cheque> chequeList);

    List<Cheque> getHighValueCheques(List<Cheque> chequeList);

}
