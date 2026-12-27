package me.doftvisual.launcher;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("DoftVisual Launcher");
            frame.setSize(1000, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout());

            Color black = new Color(12, 12, 12);
            Color panel = new Color(22, 22, 22);
            Color white = Color.WHITE;

            JPanel sidebar = new JPanel();
            sidebar.setBackground(panel);
            sidebar.setPreferredSize(new Dimension(220, 600));
            sidebar.setLayout(new GridLayout(7, 1, 0, 10));

            JLabel logo = new JLabel("  DOFTVISUAL");
            logo.setForeground(white);
            logo.setFont(new Font("Arial", Font.BOLD, 23));
            sidebar.add(logo);

            sidebar.add(menuButton("HOME"));
            sidebar.add(menuButton("VERSIONS"));
            sidebar.add(menuButton("SETTINGS"));
            sidebar.add(menuButton("PROFILE"));

            JPanel center = new JPanel();
            center.setBackground(black);
            center.setLayout(new GridBagLayout());

            JLabel title = new JLabel("DOFTVISUAL");
            title.setForeground(white);
            title.setFont(new Font("Arial", Font.BOLD, 48));

            JButton play = new JButton("PLAY");
            play.setFont(new Font("Arial", Font.BOLD, 24));
            play.setBackground(white);
            play.setForeground(black);
            play.setPreferredSize(new Dimension(220, 60));

            JPanel content = new JPanel();
            content.setBackground(black);
            content.setLayout(new GridLayout(3, 1, 0, 20));
            content.add(title);
            content.add(new JLabel(" ", SwingConstants.CENTER));
            content.add(play);

            center.add(content);

            frame.add(sidebar, BorderLayout.WEST);
            frame.add(center, BorderLayout.CENTER);
            frame.setVisible(true);
        });
    }

    private static JButton menuButton(String text) {
        JButton button = new JButton(text);
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(22, 22, 22));
        button.setFocusPainted(false);
        return button;
    }
}
