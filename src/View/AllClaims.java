package View;
import javax.swing.*;
import java.util.List;
import Model.Claim;

public class AllClaims extends JPanel {

    private JLabel allClaims;
    private JScrollPane jScrollPane1;
    private JList<String> listClaims;
    private JButton toSubmitPage;

    public AllClaims(View view) {
        initComponents(view);
    }

    public void initComponents(View view) {

        allClaims = new JLabel();
        jScrollPane1 = new JScrollPane();
        listClaims = new JList<>();
        toSubmitPage = new JButton();

        allClaims.setText("All Claims");

        listClaims.setModel(new AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(listClaims);

        toSubmitPage.setText("Compensation");
        toSubmitPage.addActionListener(e -> {
            view.showCard("submit");
        });

        GroupLayout layout = new GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 339, GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(28, 28, 28)
                                .addComponent(toSubmitPage))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(allClaims)))
                .addContainerGap(41, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(allClaims)
                .addGap(18, 18, 18)
                .addComponent(toSubmitPage)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(53, 53, 53))
        ); 
    }

    public void setData(List<Claim> claims) {
        DefaultListModel<String> model = new DefaultListModel<>();

        for (Claim c : claims) {
            String text =
                c.getClaimant().getClaimantId() + " | " +
                c.getClaimant().getFirstName() + " " +
                c.getClaimant().getLastName() + " | " +
                c.getStatus();

            if ("Calculated".equals(c.getStatus())) {
                text += " | " + String.format("%,.0f", c.getCompensation());
            }

            model.addElement(text);
        }

        listClaims.setModel(model);
    }


}
