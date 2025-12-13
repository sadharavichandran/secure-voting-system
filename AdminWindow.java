import javax.swing.*;
import java.awt.*;
import java.util.Map;
import java.util.HashMap;

class AdminWindow extends JFrame {
    JTextArea stats = new JTextArea(), log = new JTextArea();
    JPanel chart = new JPanel();

    AdminWindow() {
        setTitle("Admin");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel h = new JLabel("ADMIN DASHBOARD", JLabel.CENTER);
        h.setFont(new Font("Arial", Font.BOLD, 20));
        h.setBackground(Color.RED);
        h.setOpaque(true);
        h.setForeground(Color.WHITE);
        add(h, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        stats.setEditable(false);
        tabs.add("Statistics", new JScrollPane(stats));
        chart.setLayout(new BoxLayout(chart, BoxLayout.Y_AXIS));
        tabs.add("Results", new JScrollPane(chart));
        log.setEditable(false);
        tabs.add("Audit", new JScrollPane(log));
        add(tabs, BorderLayout.CENTER);

        JPanel south = new JPanel();
        JButton refresh = new JButton("Refresh");
        refresh.addActionListener(e -> update());
        JButton verify = new JButton("Verify Logs");
        verify.addActionListener(e -> {
            boolean ok = VotingSystemMain.verifyLogIntegrity();
            if (ok) {
                JOptionPane.showMessageDialog(this, "✅ Log integrity OK.");
            } else {
                JOptionPane.showMessageDialog(this, "❌ Log integrity FAILED! Potential tampering detected.");
            }
            update();
        });
        south.add(refresh);
        south.add(verify);
        add(south, BorderLayout.SOUTH);

        update();
        setVisible(true);
    }

    void update() {
        int total = VotingSystemMain.voters.size(), voted = 0;
        for (String[] v : VotingSystemMain.voters.values()) if (v[4].equals("yes")) voted++;
        double turn = total > 0 ? voted * 100.0 / total : 0;

        stats.setText(String.format("STATISTICS\n\nTotal: %d\nVoted: %d\nTurnout: %.2f%%\nPending: %d",
                total, voted, turn, total - voted));

        chart.removeAll();
        chart.add(new JLabel("RESULTS"));
        chart.add(Box.createVerticalStrut(20));
        for (Map.Entry<String, Integer> e : VotingSystemMain.results.entrySet()) {
            JPanel p = new JPanel(new BorderLayout());
            p.setMaximumSize(new Dimension(800, 50));
            p.add(new JLabel(e.getKey() + ": " + e.getValue()), BorderLayout.NORTH);
            int pct = voted > 0 ? e.getValue() * 100 / voted : 0;
            JProgressBar bar = new JProgressBar(0, 100);
            bar.setValue(pct);
            bar.setString(pct + "%");
            bar.setStringPainted(true);
            p.add(bar, BorderLayout.CENTER);
            chart.add(p);
            chart.add(Box.createVerticalStrut(10));
        }
        chart.revalidate();
        chart.repaint();

        StringBuilder l = new StringBuilder("AUDIT LOG\n\n");
        for (String s : VotingSystemMain.logs) l.append(s).append("\n");
        log.setText(l.toString());
    }
}
