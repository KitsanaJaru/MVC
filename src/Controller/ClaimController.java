package Controller;

import Model.*;
import View.*;

import java.util.List;
import java.util.Map;

public class ClaimController {

    private ClaimRepository repo;
    private View frame;

    private Map<String, Claimant> claimants;
    private List<Claim> claims;

    public ClaimController() {
        repo = new ClaimRepository();
    }

    public void start(View view) {
        try {
            frame = view;

            claimants = repo.loadClaimants("Data/Claimants.csv");
            claims = repo.loadClaims("Data/Claims.csv", claimants);

            for (Claim claim : claims) {
                if ("Calculated".equals(claim.getStatus())) {
                    calculateClaim(claim);
                }
            }

            // frame.showAllClaims(claims);
            // frame.setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View เรียกเมื่อต้องการคำนวณ
    public void calculateClaim(Claim claim) {
        double amount = claim.calculateCompensation();
        claim.setCompensation(amount);   // เก็บไว้
        claim.setStatus("Calculated");

        try {
            repo.saveCompensation(claim.getClaimId(), amount);
            claim.setStatus("Calculated");

            frame.showAllClaims(claims); // กลับหน้ารายการ
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void submitClaim(String fName, String lName,
                        String incomeText, String type) {

        double income = Double.parseDouble(incomeText);
        String claimId = "C" + (claims.size() + 1);

        // create Claim + calculate
        Claimant claimant = new Claimant(claimId,fName, lName, income, type);
        Claim claim = null;

        switch (type) {
            case "Low Income":
                claim = new LowIncomeClaim(
                    claimId, 
                    claimant, 
                    java.time.LocalDate.now(), 
                    "Calculated");
                break;
        
            case "High Income":
                claim = new HighIncomeClaim(
                    claimId, 
                    claimant, 
                    java.time.LocalDate.now(),
                    "Calculated");
                break;
                
            case "General":
                claim = new GeneralClaim(
                    claimId, 
                    claimant, 
                    java.time.LocalDate.now(),
                    "Calculated");
                break;
            
            default:
                break;
        }

        claims.add(claim);

        double amount = claim.calculateCompensation();
        claim.setCompensation(amount);

        frame.showMessage(
            "Compensation calculated: " + amount + " THB"
        );

        frame.showAllClaims(claims);
    }


    // public void showSubmitPage() {
    //     frame.showSubmitPage();
    // }
}
