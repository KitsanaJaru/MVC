package Model;

public class LoginModel {
    String ID;
    String password;
    String role;
    boolean status;

    LoginModel(String id, String password, String role, boolean status) {
        this.ID = id;
        this.password = password;
        this.role = role;
        this.status = status;
    }   

    public String getID() {
        return ID;
    }
    public void setID(String ID) {
        this.ID = ID;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
}
