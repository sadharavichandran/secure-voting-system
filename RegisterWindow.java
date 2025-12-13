import javax.swing.*;
import java.awt.*;

class RegisterWindow extends JFrame {
    JTextField name = new JTextField(), aadhaar = new JTextField(),
            phone = new JTextField(), id = new JTextField();
    JPasswordField pass = new JPasswordField();

    RegisterWindow() {
        setTitle("Register");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(7, 2, 10, 10));

        add(new JLabel("Name:"));
        add(name);
        add(new JLabel("Aadhaar(12):"));
        add(aadhaar);
        add(new JLabel("Phone(10):"));
        add(phone);
        add(new JLabel("ID:"));
        add(id);
        add(new JLabel("Password:"));
        add(pass);

        JButton reg = new JButton("Register"), back = new JButton("Back");
        reg.addActionListener(e -> {
            if (!aadhaar.getText().matches("\\d{12}")) {
                JOptionPane.showMessageDialog(this, "Invalid Aadhaar!");
                return;
            }
            if (!phone.getText().matches("\\d{10}")) {
                JOptionPane.showMessageDialog(this, "Invalid Phone!");
                return;
            }

            // **************************************
            // Added: Aadhaar duplicate check
            // **************************************
            for (String[] data : VotingSystemMain.voters.values()) {
                if (data[1].equals(aadhaar.getText())) {
                    JOptionPane.showMessageDialog(this, "Aadhaar already registered!");
                    return;
                }
            }
            // **************************************

            if (VotingSystemMain.voters.containsKey(id.getText())) {
                JOptionPane.showMessageDialog(this, "ID exists!");
                return;
            }
            VotingSystemMain.voters.put(id.getText(),
                    new String[]{name.getText(), aadhaar.getText(), phone.getText(),
                            new String(pass.getPassword()), "no"});
            VotingSystemMain.addLog("Registered: " + id.getText());
            JOptionPane.showMessageDialog(this, "Success! ID: " + id.getText());
            dispose();
        });
        back.addActionListener(e -> dispose());
        add(reg);
        add(back);
        setVisible(true);
    }
}
