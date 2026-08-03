package com.iispl.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.iispl.enums.ChequePriority;
import com.iispl.enums.ChequeStatus;
import com.iispl.enums.ClearZone;



public class Cheque implements Comparable<Cheque>{
	private String chequeNumber;
    private String drawerName;
    private String presentingBank;
    private BigDecimal chequeAmount;
    private LocalDate chequeDate;
    private LocalDate presentedDate;
    private ChequePriority priority;
    private ChequeStatus status;
    private ClearZone clearZone;

    
	public Cheque(String chequeNumber, String drawerName, String presentingBank, BigDecimal chequeAmount,
			LocalDate chequeDate, LocalDate presentedDate, ChequePriority priority, ChequeStatus status, ClearZone clearZone) {
		this.chequeNumber = chequeNumber;
		this.drawerName = drawerName;
		this.presentingBank = presentingBank;
		this.chequeAmount = chequeAmount;
		this.chequeDate = chequeDate;
		this.presentedDate = presentedDate;
		this.priority = priority;
		this.status = status;
		this.clearZone = clearZone;
	}
	


	public String getChequeNumber() {
		return chequeNumber;
	}



	public void setChequeNumber(String chequeNumber) {
		this.chequeNumber = chequeNumber;
	}



	public String getDrawerName() {
		return drawerName;
	}



	public void setDrawerName(String drawerName) {
		this.drawerName = drawerName;
	}



	public String getPresentingBank() {
		return presentingBank;
	}



	public void setPresentingBank(String presentingBank) {
		this.presentingBank = presentingBank;
	}



	public BigDecimal getChequeAmount() {
		return chequeAmount;
	}



	public void setChequeAmount(BigDecimal chequeAmount) {
		this.chequeAmount = chequeAmount;
	}



	public LocalDate getChequeDate() {
		return chequeDate;
	}



	public void setChequeDate(LocalDate chequeDate) {
		this.chequeDate = chequeDate;
	}



	public LocalDate getPresentedDate() {
		return presentedDate;
	}



	public void setPresentedDate(LocalDate presentedDate) {
		this.presentedDate = presentedDate;
	}



	public ChequePriority getPriority() {
		return priority;
	}



	public void setPriority(ChequePriority priority) {
		this.priority = priority;
	}



	public ChequeStatus getStatus() {
		return status;
	}



	public void setStatus(ChequeStatus status) {
		this.status = status;
	}
	

	public ClearZone getClearZone() {
		return clearZone;
	}



	public void setClearZone(ClearZone clearZone) {
		this.clearZone = clearZone;
	}



	@Override
	public int compareTo(Cheque o) {
		// TODO Auto-generated method stub
		return this.chequeNumber.compareTo(o.chequeNumber);
	}
	//String.format() formats the string
	@Override
	public String toString() {
		return String.format(
	            "%-12s %-20s %-18s %-12s %-15s %-17s %-10s %-20s %-15s",
	            chequeNumber,
	            drawerName,
	            presentingBank,
	            chequeAmount,
	            chequeDate,
	            presentedDate,
	            priority,
	            status,
	            clearZone );
	}

}
