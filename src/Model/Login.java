package Model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class Login {
    public LoginModel loginData;
    private Map<String, LoginModel> loginList;
    
    public Login() {
        initial();
    }

    private void initial() {
        loadData("Data/LoginID.csv");
    }

    private void loadData(String filePath) {
        loginList = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                LoginModel c = new LoginModel(
                        data[0],                        // ID
                        data[1],                        // Password
                        data[2],                        // Role
                        Boolean.parseBoolean(data[3])   // status
                );
                loginList.put(c.getID(), c);
            }
        }
        catch (Exception e) {
            // TODO: handle exception
        }
    }

    public boolean validateLogin(String id, String password) {
        LoginModel user = loginList.get(id);
        if (user != null && user.getPassword().equals(password)) {
            return true;
        }
        return false;
    }
}

