package View;
import javax.swing.*;

import Controller.ClaimController;
import Model.Claim;
import java.util.List;

import java.awt.*;

public class View extends JFrame {
    public ClaimController controller;
    private CardLayout cardLayout = new CardLayout();

    private AllClaims allClaims;
    private SubmitClaims submitClaims;

    public View(ClaimController controller) {
        this.controller = controller;
        initComponents();
    }

    public void initComponents() {
        allClaims = new AllClaims(this);
        submitClaims = new SubmitClaims(this);
        Login login = new Login(this);

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(cardLayout);

        getContentPane().add(login, "login");
        getContentPane().add(allClaims, "all");
        getContentPane().add(submitClaims, "submit");

        pack();      
    }

    public void showCard(String name) {
        cardLayout.show(getContentPane(), name);
    }

    public void showAllClaims(List<Claim> claims) {
        allClaims.setData(claims);
        cardLayout.show(getContentPane(), "all");
    }
    
    public void onSubmitClaim(String fName, String lName,
                          String income, String type) {

        controller.submitClaim(fName, lName, income, type);
    }

    public void resetSubmitForm() {
        submitClaims.resetForm();
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(
            this,                       // parent component
            message,   // ข้อความ
            "Success",                  // title
            JOptionPane.INFORMATION_MESSAGE
        );

        resetSubmitForm();
    }
}
