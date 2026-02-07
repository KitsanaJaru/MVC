package View;

import javax.swing.*;

import Controller.LoginController;

public class Login extends JPanel {

    private JButton loginBtn;
    private JLabel loginLabel;
    private JLabel idLabel;
    private JLabel passwordLabel;
    private JPasswordField passwordField;
    private JTextField idTextfield;
    private View view;

    public Login(View view) {
        this.view = view;
        initComponents();
    }

    public void initComponents() {
        loginLabel = new JLabel();
        idTextfield = new JTextField();
        idLabel = new JLabel();
        passwordLabel = new JLabel();
        passwordField = new JPasswordField();
        loginBtn = new JButton();

        loginLabel.setText("Login");

        idTextfield.setColumns(10);

        idLabel.setText("ID");

        passwordLabel.setText("Password");
        passwordField.setColumns(10);

        loginBtn.setText("Login");
        loginBtn.addActionListener(e -> {
            new LoginController(view).ValidateLogin(
                idTextfield.getText(),
                new String(passwordField.getPassword())
            );
        });

        GroupLayout layout = new GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(88, 88, 88)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addComponent(idLabel)
                            .addComponent(passwordLabel))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addComponent(loginBtn)
                            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                                .addComponent(idTextfield)
                                .addComponent(passwordField, GroupLayout.DEFAULT_SIZE, 108, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(165, 165, 165)
                        .addComponent(loginLabel)))
                .addContainerGap(149, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addComponent(loginLabel)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(idTextfield, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addComponent(idLabel))
                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(passwordLabel)
                    .addComponent(passwordField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(loginBtn)
                .addContainerGap(115, Short.MAX_VALUE))
        );
    }
}
