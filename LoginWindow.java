import javax.swing.*;
import java.awt.*;
import java.util.*;

class LoginWindow extends JFrame {
    JTextField idField = new JTextField(15);
    JPasswordField passField = new JPasswordField(15);

    LoginWindow() {
        setTitle("Voting System");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 1, 10, 10));
        setLocationRelativeTo(null);

        add(new JLabel("🗳 SECURE VOTING SYSTEM", JLabel.CENTER));
        JPanel p1 = new JPanel();
        p1.add(new JLabel("ID:"));
        p1.add(idField);
        add(p1);

        JPanel p2 = new JPanel();
        p2.add(new JLabel("Pass:"));
        p2.add(passField);
        add(p2);

        JPanel p3 = new JPanel();
        JButton login = new JButton("Login"), reg = new JButton("Register"), admin = new JButton("Admin");
        login.addActionListener(e -> login());
        reg.addActionListener(e -> new RegisterWindow());
        admin.addActionListener(e -> {
            if ("admin123".equals(JOptionPane.showInputDialog("Admin Pass:"))) new AdminWindow();
        });
        p3.add(login);
        p3.add(reg);
        p3.add(admin);
        add(p3);
        add(new JLabel("Test: V001/pass123", JLabel.CENTER));
        setVisible(true);
    }

    void login() {
        String id = idField.getText(), pass = new String(passField.getPassword());
        if (!VotingSystemMain.voters.containsKey(id) || !VotingSystemMain.voters.get(id)[3].equals(pass)) {
            JOptionPane.showMessageDialog(this, "Invalid!");
            return;
        }
        if (VotingSystemMain.voters.get(id)[4].equals("yes")) {
            JOptionPane.showMessageDialog(this, "Already voted!");
            return;
        }

        String otp = String.format("%06d", new Random().nextInt(1000000));
        VotingSystemMain.addLog("OTP generated for " + id);
        JOptionPane.showMessageDialog(this, "OTP: " + otp);

        if (otp.equals(JOptionPane.showInputDialog("Enter OTP:"))) {
            VotingSystemMain.addLog("OTP verified for " + id);
            new VotingWindow(id);
        }
    }
}
