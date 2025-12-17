package JavaBean;

import java.awt.*;
import java.io.Serializable;
import javax.swing.*;

public class BeanSwing extends JFrame implements Serializable {

    private JTextField t1;   // username
    private JTextField t3;   // address
    private JTextField t4;   // email
    private JPasswordField t2; // password
    private JButton b1;
    private JRadioButton rbMale, rbFemale;

    // Getters & Setters (JavaBean style)
    public JTextField getT1() { return t1; }
    public void setT1(JTextField t1) { this.t1 = t1; }

    public JTextField getT3() { return t3; }
    public void setT3(JTextField t3) { this.t3 = t3; }

    public JTextField getT4() { return t4; }
    public void setT4(JTextField t4) { this.t4 = t4; }

    public JPasswordField getT2() { return t2; }
    public void setT2(JPasswordField t2) { this.t2 = t2; }

    public JButton getB1() { return b1; }
    public void setB1(JButton b1) { this.b1 = b1; }

    public BeanSwing() {

        setTitle("Arpana Login Form");
        setSize(450, 300);
        setLayout(new GridBagLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Username
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Enter Fullname:"), gbc);

        gbc.gridx = 1;
        t1 = new JTextField(15);
        add(t1, gbc);

        // Address
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Enter address:"), gbc);

        gbc.gridx = 1;
        t3 = new JTextField(15);
        add(t3, gbc);

        // Email
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Enter email:"), gbc);

        gbc.gridx = 1;
        t4 = new JTextField(15);
        add(t4, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("Enter password:"), gbc);

        gbc.gridx = 1;
        t2 = new JPasswordField(15);
        add(t2, gbc);

        // Gender
        gbc.gridx = 0;
        gbc.gridy = 4;
        add(new JLabel("Gender:"), gbc);

        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");

        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMale);
        bg.add(rbFemale);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        genderPanel.add(rbMale);
        genderPanel.add(rbFemale);

        gbc.gridx = 1;
        add(genderPanel, gbc);

        // Login Button
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.EAST;

        b1 = new JButton("Login");
        add(b1, gbc);

        // Button Action
        b1.addActionListener(e -> {
            String user = t1.getText();
            String address = t3.getText();
            String email = t4.getText();
            String pass = new String(t2.getPassword());
            String gender = rbMale.isSelected() ? "Male" :
                    rbFemale.isSelected() ? "Female" : "Not selected";

            JOptionPane.showMessageDialog(this,
                    "Username: " + user +
                            "\nAddress: " + address +
                            "\nEmail: " + email +
                            "\nPassword: " + pass +
                            "\nGender: " + gender);
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
