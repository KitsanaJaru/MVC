package Model;

import java.time.LocalDate;

public class HighIncomeClaim extends Claim {

    public HighIncomeClaim(String claimId, Claimant claimant,
                           LocalDate submitDate, String status) {
        super(claimId, claimant, submitDate, status);
    }

    @Override
    public double calculateCompensation() {
        double amount = claimant.getMonthlyIncome() / 5;
        return Math.min(amount, 20000);
    }
}
