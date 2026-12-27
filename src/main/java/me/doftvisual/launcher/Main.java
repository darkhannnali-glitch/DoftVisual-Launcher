package me.doftvisual.launcher;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class Main {

    static Color purple = new Color(155, 75, 255);
    static Color dark = new Color(13, 10, 23);

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("DoftVisual Launcher");
            frame.setSize(1100, 650);
            frame.setMinimumSize(new Dimension(900, 550));
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout());

            JPanel sidebar = new JPanel();
            sidebar.setPreferredSize(new Dimension(220, 650));
            sidebar.setBackground(new Color(15, 11, 26));
            sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
            sidebar.setBorder(BorderFactory.createEmptyBorder(30, 20, 20, 20));

            JLabel logo = new JLabel("  👑 DV");
            logo.setForeground(purple);
            logo.setFont(new Font("Arial", Font.BOLD, 30));
            sidebar.add(logo);
            sidebar.add(Box.createVerticalStrut(55));

            addMenu(sidebar, "HOME");
            addMenu(sidebar, "VERSIONS");
            addMenu(sidebar, "SETTINGS");
            addMenu(sidebar, "PROFILE");

            sidebar.add(Box.createVerticalGlue());

            JLabel premium = new JLabel("  ★ PREMIUM");
            premium.setForeground(purple);
            premium.setFont(new Font("Arial", Font.BOLD, 18));
            sidebar.add(premium);

            JPanel main = new JPanel(new BorderLayout()) {
                Image background;

                {
                    try {
                        background = ImageIO.read(
                            Main.class.getResource("/background.png")
                        );
                    } catch (Exception e) {
                        background = null;
                    }
                }

                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    if (background != null) {
                        g.drawImage(background, 0, 0,
                            getWidth(), getHeight(), this);
                    } else {
                        g.setColor(dark);
                        g.fillRect(0, 0, getWidth(), getHeight());
                    }
                    g.setColor(new Color(10, 5, 20, 150));
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            };

            JPanel center = new JPanel();
            center.setOpaque(false);
            center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

            JLabel welcome = new JLabel("WELCOME TO");
            welcome.setForeground(Color.WHITE);
            welcome.setFont(new Font("Arial", Font.BOLD, 22));
            welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel title = new JLabel("DOFTVISUAL");
            title.setForeground(purple);
            title.setFont(new Font("Arial", Font.BOLD, 58));
            title.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel subtitle = new JLabel("PLAY  •  ENJOY  •  BE BETTER");
            subtitle.setForeground(Color.WHITE);
            subtitle.setFont(new Font("Arial", Font.BOLD, 16));
            subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

            JButton play = new JButton("PLAY");
            play.setAlignmentX(Component.CENTER_ALIGNMENT);
            play.setMaximumSize(new Dimension(250, 60));
            play.setFont(new Font("Arial", Font.BOLD, 25));
            play.setBackground(purple);
            play.setForeground(Color.WHITE);
            play.setFocusPainted(false);
            play.setBorderPainted(false);

            center.add(Box.createVerticalGlue());
            center.add(welcome);
            center.add(Box.createVerticalStrut(10));
            center.add(title);
            center.add(Box.createVerticalStrut(10));
            center.add(subtitle);
            center.add(Box.createVerticalStrut(45));
            center.add(play);
            center.add(Box.createVerticalGlue());

            main.add(center, BorderLayout.CENTER);

            JLabel footer = new JLabel(
                "  MINECRAFT 1.21.11       ● ONLINE       DOFTVISUAL LAUNCHER"
            );
            footer.setForeground(Color.WHITE);
            footer.setFont(new Font("Arial", Font.BOLD, 13));
            footer.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
            footer.setOpaque(false);

            main.add(footer, BorderLayout.SOUTH);

            frame.add(sidebar, BorderLayout.WEST);
            frame.add(main, BorderLayout.CENTER);
            frame.setVisible(true);
        });
    }

    private static void addMenu(JPanel panel, String name) {
        JButton button = new JButton(name);
        button.setMaximumSize(new Dimension(180, 45));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(15, 11, 26));
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        panel.add(button);
        panel.add(Box.createVerticalStrut(12));
    }
}
