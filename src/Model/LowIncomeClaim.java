package Model;

import java.time.LocalDate;

public class LowIncomeClaim extends Claim {

    public LowIncomeClaim(String claimId, Claimant claimant,
                          LocalDate submitDate, String status) {
        super(claimId, claimant, submitDate, status);
    }

    @Override
    public double calculateCompensation() {
        return 6500;
    }
}
