package Model;

import java.time.LocalDate;

public abstract class Claim {
    protected String claimId;
    protected Claimant claimant;
    protected LocalDate submitDate;
    protected String status;

    private double compensation;
    protected double income;

    public Claim(String claimId, Claimant claimant, LocalDate submitDate, String status) {
        this.claimId = claimId;
        this.claimant = claimant;
        this.submitDate = submitDate;
        this.status = status;
        this.income = claimant.getMonthlyIncome();
    }

    public abstract double calculateCompensation();

    public String getClaimId() { return claimId; }
    public Claimant getClaimant() { return claimant; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getCompensation() {
        return compensation;
    }
    public void setCompensation(double compensation) {
        this.compensation = compensation;
    }
}
