
package me.doftvisual.launcher;

import javax.swing.*;
import java.awt.*;

public class Main {

    static Color black = new Color(12, 10, 18);
    static Color panel = new Color(24, 18, 35);
    static Color purple = new Color(145, 70, 255);
    static Color white = Color.WHITE;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("DoftVisual Launcher");
            frame.setSize(1000, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout());
            frame.getContentPane().setBackground(black);

            JPanel sidebar = new JPanel();
            sidebar.setBackground(panel);
            sidebar.setPreferredSize(new Dimension(220, 600));
            sidebar.setLayout(new GridLayout(7, 1, 0, 10));

            JLabel logo = new JLabel("  DOFTVISUAL");
            logo.setForeground(purple);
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
            title.setForeground(purple);
            title.setFont(new Font("Arial", Font.BOLD, 48));

            JButton play = new JButton("PLAY");
            play.setFont(new Font("Arial", Font.BOLD, 24));
            play.setBackground(purple);
            play.setForeground(white);
            play.setFocusPainted(false);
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
        button.setBackground(panel);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        return button;
    }
}
