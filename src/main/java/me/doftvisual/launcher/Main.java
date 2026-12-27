package me.doftvisual.launcher;

import javax.swing.*;
import java.awt.*;

public class Main {

    static Color bg = new Color(9, 7, 16);
    static Color panel = new Color(19, 14, 31);
    static Color purple = new Color(145, 65, 255);

    static JFrame frame;
    static JPanel content;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createWindow());
    }

    static void createWindow() {
        frame = new JFrame("DoftVisual Launcher");
        frame.setSize(1100, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 650));
        sidebar.setBackground(panel);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(30, 20, 20, 20));

        JLabel logo = new JLabel("👑 DOFTVISUAL");
        logo.setForeground(purple);
        logo.setFont(new Font("Arial", Font.BOLD, 25));
        sidebar.add(logo);

        sidebar.add(Box.createVerticalStrut(60));

        addMenu(sidebar, "HOME");
        addMenu(sidebar, "VERSIONS");
        addMenu(sidebar, "SETTINGS");
        addMenu(sidebar, "PROFILE");

        sidebar.add(Box.createVerticalGlue());

        JLabel premium = new JLabel("★ PREMIUM");
        premium.setForeground(purple);
        premium.setFont(new Font("Arial", Font.BOLD, 18));
        sidebar.add(premium);

        content = new JPanel(new BorderLayout());
        content.setBackground(bg);

        showHome();

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(content, BorderLayout.CENTER);

        frame.setVisible(true);
    }

    static void addMenu(JPanel sidebar, String name) {
        JButton button = new JButton(name);
        button.setMaximumSize(new Dimension(190, 45));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setForeground(Color.WHITE);
        button.setBackground(panel);
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> showPage(name));

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(12));
    }

    static void showPage(String name) {
        if (name.equals("HOME")) showHome();
        else {
            content.removeAll();

            JLabel title = new JLabel(name, SwingConstants.CENTER);
            title.setForeground(purple);
            title.setFont(new Font("Arial", Font.BOLD, 40));

            content.add(title, BorderLayout.CENTER);
            content.revalidate();
            content.repaint();
        }
    }

    static void showHome() {
        content.removeAll();

        JPanel center = new JPanel();
        center.setBackground(bg);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JLabel welcome = new JLabel("WELCOME TO");
        welcome.setForeground(Color.LIGHT_GRAY);
        welcome.setFont(new Font("Arial", Font.BOLD, 20));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("DOFTVISUAL");
        title.setForeground(purple);
        title.setFont(new Font("Arial", Font.BOLD, 60));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("PLAY  •  ENJOY  •  BE BETTER");
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.BOLD, 15));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton play = new JButton("PLAY");
        play.setMaximumSize(new Dimension(260, 65));
        play.setAlignmentX(Component.CENTER_ALIGNMENT);
        play.setBackground(purple);
        play.setForeground(Color.WHITE);
        play.setFont(new Font("Arial", Font.BOLD, 25));
        play.setFocusPainted(false);
        play.setBorderPainted(false);

        play.addActionListener(e ->
            JOptionPane.showMessageDialog(frame,
                "Minecraft launcher is being developed!")
        );

        center.add(Box.createVerticalGlue());
        center.add(welcome);
        center.add(Box.createVerticalStrut(12));
        center.add(title);
        center.add(Box.createVerticalStrut(10));
        center.add(subtitle);
        center.add(Box.createVerticalStrut(45));
        center.add(play);
        center.add(Box.createVerticalGlue());

        content.add(center, BorderLayout.CENTER);

        content.revalidate();
        content.repaint();
    }
}
