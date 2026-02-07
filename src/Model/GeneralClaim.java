package Model;

import java.time.LocalDate;

public class GeneralClaim extends Claim {

    public GeneralClaim(String claimId, Claimant claimant,
                        LocalDate submitDate, String status) {
        super(claimId, claimant, submitDate, status);
    }

    @Override
    public double calculateCompensation() {
        double amount = income;
        return Math.min(amount, 20000);
    }
}
