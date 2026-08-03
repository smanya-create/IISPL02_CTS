package com.iispl.repository;

import java.util.ArrayList;
import java.util.List;

import com.iispl.enums.ChequePriority;
import com.iispl.enums.ChequeStatus;
import com.iispl.enums.ClearZone;
import com.iispl.model.Cheque;

public class ChequeRepository {
	// Stores the original sample data
    private static List<Cheque> sampleCheques = new ArrayList<>();

    // Stores only validated cheques
    private static List<Cheque> chequeList = new ArrayList<>();
//cheques will be loaded during the class loading itself
    static {

        sampleCheques.add(new Cheque("CHQ1001", "Rahul Sharma", "SBI",
                new java.math.BigDecimal("50000"),
                java.time.LocalDate.of(2026, 8, 1),
                java.time.LocalDate.of(2026, 7, 2),
                ChequePriority.HIGH,
                ChequeStatus.RECEIVED,
                ClearZone.LOCAL));

        sampleCheques.add(new Cheque("CHQ1002", "Anjali Nair", "HDFC",
                new java.math.BigDecimal("250000"),
                java.time.LocalDate.of(2026, 7, 3),
                java.time.LocalDate.of(2026, 7, 4),
                ChequePriority.HIGH,
                ChequeStatus.VALIDATED,
                ClearZone.OUTSTATION));

        sampleCheques.add(new Cheque("CHQ1002", "Kiran Kumar", "ICICI",
                new java.math.BigDecimal("15000"),
                java.time.LocalDate.of(2026, 7, 5),
                java.time.LocalDate.of(2026, 7, 5),
                ChequePriority.LOW,
                ChequeStatus.ACCEPTED,
                ClearZone.OUTSTATION));

        sampleCheques.add(new Cheque("CHQ1004", "Megha Joseph", "Axis Bank",
                new java.math.BigDecimal("120000"),
                java.time.LocalDate.of(2026, 7, 6),
                java.time.LocalDate.of(2026, 7, 7),
               ChequePriority.NORMAL,
                ChequeStatus.VALIDATED,
                ClearZone.LOCAL));

        sampleCheques.add(new Cheque("CHQ1005", "Akhil Das", "Canara Bank",
                new java.math.BigDecimal("350000"),
                java.time.LocalDate.of(2026, 7, 8),
                java.time.LocalDate.of(2026, 7, 9),
                ChequePriority.HIGH,
                ChequeStatus.ACCEPTED,
                ClearZone.OUTSTATION));

        sampleCheques.add(new Cheque("CHQ1006", "Riya Menon", "SBI",
                new java.math.BigDecimal("50000"),
                java.time.LocalDate.of(2026, 7, 10),
                java.time.LocalDate.of(2026, 7, 11),
                ChequePriority.LOW,
                ChequeStatus.REJECTED,
                ClearZone.LOCAL));

        sampleCheques.add(new Cheque("CHQ1007", "John Mathew", "Federal Bank",
                new java.math.BigDecimal("180000"),
                java.time.LocalDate.of(2026, 7, 12),
                java.time.LocalDate.of(2026, 7, 13),
                ChequePriority.NORMAL,
                ChequeStatus.RECEIVED,
                ClearZone.LOCAL));

        sampleCheques.add(new Cheque("CHQ1008", "Sneha Pillai", "ICICI",
                new java.math.BigDecimal("450000"),
                java.time.LocalDate.of(2026, 7, 14),
                java.time.LocalDate.of(2026, 7, 15),
                ChequePriority.HIGH,
                ChequeStatus.SENT_FOR_CLEARING,
                ClearZone.OUTSTATION));

        sampleCheques.add(new Cheque("CHQ1009", "Arjun Roy", "HDFC",
                new java.math.BigDecimal("50000"),
                java.time.LocalDate.of(2026, 7, 16),
                java.time.LocalDate.of(2026, 7, 17),
               ChequePriority.LOW,
                ChequeStatus.VALIDATED,
                ClearZone.OUTSTATION));

        sampleCheques.add(new Cheque("CHQ1010", "Neha Gupta", "Axis Bank",
                new java.math.BigDecimal("220000"),
                java.time.LocalDate.of(2026, 7, 18),
                java.time.LocalDate.of(2026, 7, 19),
               ChequePriority.HIGH,
                ChequeStatus.RECEIVED,
                ClearZone.LOCAL));

        sampleCheques.add(new Cheque("CHQ1011", "Vikas Rao", "Canara Bank",
                new java.math.BigDecimal("85000"),
                java.time.LocalDate.of(2026, 7, 20),
                java.time.LocalDate.of(2026, 7, 20),
               ChequePriority.NORMAL,
                ChequeStatus.ACCEPTED,
                ClearZone.OUTSTATION));

        // Invalid cheque (amount = 0)
        sampleCheques.add(new Cheque("CHQ1012", "Deepa Nair", "Federal Bank",
                new java.math.BigDecimal("0"),
                java.time.LocalDate.of(2026, 7, 21),
                java.time.LocalDate.of(2026, 7, 22),
                ChequePriority.LOW,
                ChequeStatus.REJECTED,
                ClearZone.LOCAL));

        sampleCheques.add(new Cheque("CHQ1013", "Asha Thomas", "SBI",
                new java.math.BigDecimal("275000"),
                java.time.LocalDate.of(2026, 7, 23),
                java.time.LocalDate.of(2026, 7, 24),
                ChequePriority.HIGH,
                ChequeStatus.SENT_FOR_CLEARING,
                ClearZone.OUTSTATION));

        sampleCheques.add(new Cheque("CHQ1014", "Nikhil Varma", "ICICI",
                new java.math.BigDecimal("120000"),
                java.time.LocalDate.of(2026, 7, 24),
                java.time.LocalDate.of(2026, 7, 25),
                ChequePriority.NORMAL,
                ChequeStatus.VALIDATED,
                ClearZone.OUTSTATION));

        sampleCheques.add(new Cheque("CHQ1015", "Priya Krishnan", "HDFC",
                new java.math.BigDecimal("95000"),
                java.time.LocalDate.of(2026, 7, 25),
                java.time.LocalDate.of(2026, 7, 26),
                ChequePriority.LOW,
                ChequeStatus.RECEIVED,
                ClearZone.LOCAL));
        sampleCheques.add(new Cheque("CHQ1015", "Priya Krishnan", "HDFC",
                new java.math.BigDecimal("95000"),
                java.time.LocalDate.of(2026, 7, 25),
                java.time.LocalDate.of(2026, 7, 26),
                ChequePriority.LOW,
                ChequeStatus.RECEIVED,
                ClearZone.LOCAL));
        
        sampleCheques.add(new Cheque("CHQ1015", "Priya Krishnan", "HDFC",
                new java.math.BigDecimal("95000"),
                java.time.LocalDate.of(2026, 7, 25),
                java.time.LocalDate.of(2026, 7, 26),
                ChequePriority.LOW,
                ChequeStatus.RECEIVED,
                ClearZone.LOCAL));
        sampleCheques.add(new Cheque("CHQ1015", "Priya Krishnan", "HDFC",
                new java.math.BigDecimal("95000"),
                java.time.LocalDate.of(2026, 7, 25),
                java.time.LocalDate.of(2026, 7, 26),
                ChequePriority.LOW,
                ChequeStatus.RECEIVED,
                ClearZone.LOCAL));
    }
//method to retrieve sample cheques
    public static List<Cheque> getSampleCheques() {
        return sampleCheques;
    }
//method to retrieve validated cheques only
    public static List<Cheque> getChequeList() {
        return chequeList;
    }
//method to add the validated cheques into the list
    public static void addCheque(Cheque cheque) {
        chequeList.add(cheque);
    }

}
