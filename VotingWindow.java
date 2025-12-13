import javax.swing.*;
import java.awt.*;
import java.util.*;

class VotingWindow extends JFrame {
    String voterId;
    ButtonGroup group = new ButtonGroup();
    Map<String, JRadioButton> buttons = new HashMap<>();

    VotingWindow(String id) {
        voterId = id;
        setTitle("Vote");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(new JLabel("Select Candidate", JLabel.CENTER), BorderLayout.NORTH);

        JPanel p = new JPanel(new GridLayout(5, 1, 10, 10));
        for (String c : VotingSystemMain.results.keySet()) {
            JRadioButton rb = new JRadioButton(c);
            group.add(rb);
            buttons.put(c, rb);
            p.add(rb);
        }
        add(p, BorderLayout.CENTER);

        JButton submit = new JButton("SUBMIT");
        submit.setBackground(Color.GREEN);
        submit.addActionListener(e -> {
            String sel = null;
            for (Map.Entry<String, JRadioButton> en : buttons.entrySet())
                if (en.getValue().isSelected()) sel = en.getKey();

            if (sel == null) {
                JOptionPane.showMessageDialog(this, "Select!");
                return;
            }
            if (JOptionPane.showConfirmDialog(this, "Confirm: " + sel) == 0) {
                String encVote = VotingSystemMain.CryptoUtils.encrypt(sel);
                VotingSystemMain.results.put(sel, VotingSystemMain.results.get(sel) + 1);
                VotingSystemMain.voters.get(voterId)[4] = "yes";
                VotingSystemMain.addLog("Vote recorded: " + voterId + " | Enc: " + encVote);
                JOptionPane.showMessageDialog(this, "Success!\nVote ID: VOTE-" + System.currentTimeMillis());
                dispose();
            }
        });
        add(submit, BorderLayout.SOUTH);
        setVisible(true);
    }
}
