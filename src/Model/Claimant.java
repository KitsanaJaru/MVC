package Model;

public class Claimant {
    private String claimantId;
    private String firstName;
    private String lastName;
    private double monthlyIncome;
    private String claimantType;

    public Claimant(String claimantId, String firstName, String lastName,
                    double monthlyIncome, String claimantType) {
        this.claimantId = claimantId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.monthlyIncome = monthlyIncome;
        this.claimantType = claimantType;
    }

    public String getClaimantId() { return claimantId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public double getMonthlyIncome() { return monthlyIncome; }
    public String getClaimantType() { return claimantType; }
}
