package Zadanie;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    public Main() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        JTextField polePromien = new JTextField("30", 5);

        PanelRysowania panelRysowania = new PanelRysowania(polePromien);
        add(panelRysowania, BorderLayout.CENTER);

        JPanel dolnyPanel = new JPanel();
        dolnyPanel.add(new JLabel("Promień kulki:"));
        dolnyPanel.add(polePromien);
        dolnyPanel.setBackground(Color.LIGHT_GRAY);
        add(dolnyPanel, BorderLayout.SOUTH);

        setSize(900, 600);
        setLocationRelativeTo(null);
        setVisible(true);
        panelRysowania.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}