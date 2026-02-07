package View;
import javax.swing.*;

public class SubmitClaims extends JPanel {
    private JButton cancelButton;
    private JComboBox<String> claimTypeCombobox;
    private JLabel claimTypeLabel;
    private JLabel claimantInfo;
    private JLabel estimateAmountLabel;
    private JLabel estimateAmountOutput;
    private JTextField firstNameInput;
    private JLabel firstNameLabel;
    private JTextField incomeInput;
    private JLabel incomeLabel;
    private JTextField lastNameInput;
    private JLabel lastNameLabel;
    private JButton submitButton;
    private JLabel submitClaim;
    private View view;

    public SubmitClaims(View view) {
        this.view = view;
        initComponents();
    }

    public void initComponents() {
        submitClaim = new JLabel();
        claimantInfo = new JLabel();
        firstNameInput = new JTextField();
        firstNameLabel = new JLabel();
        lastNameLabel = new JLabel();
        incomeLabel = new JLabel();
        claimTypeLabel = new JLabel();
        lastNameInput = new JTextField();
        incomeInput = new JTextField();
        claimTypeCombobox = new JComboBox<>();
        estimateAmountLabel = new JLabel();
        estimateAmountOutput = new JLabel();
        submitButton = new JButton();
        cancelButton = new JButton();

        submitClaim.setText("Submit Compensation Claim");

        claimantInfo.setText("[ Claimant Information ]");

        firstNameLabel.setText("First Name:");
        firstNameInput.setColumns(10);;

        lastNameLabel.setText("Last Name:");
        lastNameInput.setColumns(10);;

        incomeLabel.setText("Monthly Income (THB):");
        incomeInput.setColumns(6);
        
        claimTypeLabel.setText("Claim Type:");
        claimTypeCombobox.setModel(new DefaultComboBoxModel<>(new String[] { "Low Income", "General", "High Income"}));

        estimateAmountLabel.setText("[ Estimated Compensation Amount ]");
        estimateAmountOutput.setText("THB");

        submitButton.setText("Submit");
        submitButton.addActionListener(e -> {
            view.onSubmitClaim(
                firstNameInput.getText(),
                lastNameInput.getText(),
                incomeInput.getText(),
                (String) claimTypeCombobox.getSelectedItem()
            );
        });

        cancelButton.setText("Cancel");
        cancelButton.addActionListener(e -> {
            view.showCard("all");
        });

        GroupLayout layout = new GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(incomeLabel)
                            .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(incomeInput, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lastNameLabel)
                            .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(lastNameInput, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(firstNameLabel)
                            .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(firstNameInput, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                        .addComponent(submitClaim)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(11, 11, 11)
                            .addComponent(claimantInfo))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(claimTypeLabel)
                            .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(claimTypeCombobox, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
                    .addComponent(estimateAmountLabel)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addComponent(estimateAmountOutput)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(submitButton)
                                .addGap(18, 18, 18)
                                .addComponent(cancelButton)))
                        .addGap(34, 34, 34)))
                .addContainerGap(170, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(submitClaim)
                .addGap(18, 18, 18)
                .addComponent(claimantInfo)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(firstNameLabel)
                    .addComponent(firstNameInput, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(2, 2, 2)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(lastNameLabel)
                    .addComponent(lastNameInput, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(incomeLabel)
                    .addComponent(incomeInput, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(claimTypeLabel)
                    .addComponent(claimTypeCombobox, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addComponent(estimateAmountLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(estimateAmountOutput)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(submitButton)
                    .addComponent(cancelButton))
                .addGap(23, 23, 23))
        );
    }

    public void resetForm() {
        firstNameInput.setText("");
        lastNameInput.setText("");
        incomeInput.setText("");
        claimTypeCombobox.setSelectedIndex(0);
    }
}
