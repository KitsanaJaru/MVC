package Model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ClaimRepository {

    // อ่าน Claimants.csv
    public Map<String, Claimant> loadClaimants(String filePath) throws Exception {
        Map<String, Claimant> map = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                Claimant c = new Claimant(
                        data[0],                 // claimant_id
                        data[1],                 // first_name
                        data[2],                 // last_name
                        Double.parseDouble(data[3]), // income
                        data[4]                  // type
                );
                map.put(c.getClaimantId(), c);
            }
        }
        return map;
    }

    // อ่าน Claims.csv
    public List<Claim> loadClaims(String filePath, Map<String, Claimant> claimants)
            throws Exception {

        List<Claim> claims = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                String claimId = data[0];
                String claimantId = data[1];
                LocalDate date = LocalDate.parse(data[2]);
                String status = data[3];

                Claimant claimant = claimants.get(claimantId);
                Claim claim;

                switch (claimant.getClaimantType()) {
                    case "Low Income":
                        claim = new LowIncomeClaim(claimId, claimant, date, status);
                        break;
                    case "High Income":
                        claim = new HighIncomeClaim(claimId, claimant, date, status);
                        break;
                    default:
                        claim = new GeneralClaim(claimId, claimant, date, status);
                }

                claims.add(claim);
            }
        }
        return claims;
    }

    public void saveCompensation(String claimId, double amount) throws IOException {
        FileWriter fw = new FileWriter("data/Compensations.csv", true);
        fw.write(claimId + "," + amount + "," + LocalDate.now() + "\n");
        fw.close();
    }
}
