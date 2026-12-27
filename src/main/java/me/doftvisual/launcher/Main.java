package me.doftvisual.launcher;

import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.*;
import java.awt.*;

public class Main {

    static Color BG = new Color(12, 10, 20);
    static Color PANEL = new Color(20, 16, 32);
    static Color PURPLE = new Color(155, 75, 255);
    static Color WHITE = new Color(245, 240, 255);

    static JFrame frame;
    static JPanel content;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlatDarkLaf.setup();
            createLauncher();
        });
    }

    static void createLauncher() {
        frame = new JFrame("DoftVisual Launcher");
        frame.setSize(1150, 700);
        frame.setMinimumSize(new Dimension(950, 600));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(BG);

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(240, 700));
        sidebar.setBackground(PANEL);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(30, 20, 25, 20));

        JLabel logo = new JLabel("DV");
        logo.setForeground(PURPLE);
        logo.setFont(new Font("Arial", Font.BOLD, 42));
        sidebar.add(logo);

        JLabel brand = new JLabel("DOFTVISUAL");
        brand.setForeground(WHITE);
        brand.setFont(new Font("Arial", Font.BOLD, 18));
        sidebar.add(brand);

        sidebar.add(Box.createVerticalStrut(55));

        addMenu(sidebar, "⌂   HOME");
        addMenu(sidebar, "▣   VERSIONS");
        addMenu(sidebar, "⚙   SETTINGS");
        addMenu(sidebar, "♙   PROFILE");

        sidebar.add(Box.createVerticalGlue());

        JPanel premium = new JPanel();
        premium.setBackground(new Color(38, 25, 60));
        premium.setMaximumSize(new Dimension(200, 85));
        premium.setLayout(new GridLayout(2, 1));

        JLabel premiumTitle = new JLabel("  ★ PREMIUM");
        premiumTitle.setForeground(PURPLE);
        premiumTitle.setFont(new Font("Arial", Font.BOLD, 17));

        JLabel premiumText = new JLabel("  Unlock more features");
        premiumText.setForeground(Color.LIGHT_GRAY);
        premiumText.setFont(new Font("Arial", Font.PLAIN, 11));

        premium.add(premiumTitle);
        premium.add(premiumText);
        sidebar.add(premium);

        content = new JPanel(new BorderLayout());
        content.setBackground(BG);

        showHome();

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(PANEL);
        footer.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        JLabel version = new JLabel("MINECRAFT 1.21.11");
        version.setForeground(WHITE);

        JLabel status = new JLabel("● ONLINE");
        status.setForeground(new Color(100, 230, 140));

        footer.add(version, BorderLayout.WEST);
        footer.add(status, BorderLayout.EAST);

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(content, BorderLayout.CENTER);
        frame.add(footer, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    static void addMenu(JPanel sidebar, String name) {
        JButton button = new JButton(name);
        button.setMaximumSize(new Dimension(200, 48));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setBackground(PANEL);
        button.setForeground(WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 10));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> showPage(name));

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(10));
    }

    static void showPage(String name) {
        content.removeAll();

        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BG);
        page.setBorder(BorderFactory.createEmptyBorder(45, 45, 45, 45));

        JLabel title = new JLabel(name.toUpperCase());
        title.setForeground(PURPLE);
        title.setFont(new Font("Arial", Font.BOLD, 38));

        page.add(title, BorderLayout.NORTH);

        if (name.contains("HOME")) {
            showHome();
            return;
        }

        JLabel info = new JLabel("Coming soon...");
        info.setForeground(WHITE);
        info.setFont(new Font("Arial", Font.PLAIN, 20));
        page.add(info, BorderLayout.CENTER);

        content.add(page);
        content.revalidate();
        content.repaint();
    }

    static void showHome() {
        content.removeAll();

        JPanel home = new JPanel();
        home.setBackground(BG);
        home.setLayout(new BoxLayout(home, BoxLayout.Y_AXIS));
        home.setBorder(BorderFactory.createEmptyBorder(90, 30, 60, 30));

        JLabel welcome = new JLabel("WELCOME TO");
        welcome.setForeground(Color.LIGHT_GRAY);
        welcome.setFont(new Font("Arial", Font.BOLD, 20));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("DOFTVISUAL");
        title.setForeground(PURPLE);
        title.setFont(new Font("Arial", Font.BOLD, 65));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("PLAY  •  ENJOY  •  BE BETTER");
        subtitle.setForeground(WHITE);
        subtitle.setFont(new Font("Arial", Font.BOLD, 15));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton play = new JButton("▶   PLAY");
        play.setAlignmentX(Component.CENTER_ALIGNMENT);
        play.setPreferredSize(new Dimension(270, 65));
        play.setMaximumSize(new Dimension(270, 65));
        play.setBackground(PURPLE);
        play.setForeground(Color.WHITE);
        play.setFont(new Font("Arial", Font.BOLD, 23));
        play.setFocusPainted(false);
        play.setBorderPainted(false);
        play.setCursor(new Cursor(Cursor.HAND_CURSOR));

        play.addActionListener(e ->
            JOptionPane.showMessageDialog(frame,
                "Minecraft launch will be added later.")
        );

        home.add(Box.createVerticalGlue());
        home.add(welcome);
        home.add(Box.createVerticalStrut(15));
        home.add(title);
        home.add(Box.createVerticalStrut(12));
        home.add(subtitle);
        home.add(Box.createVerticalStrut(55));
        home.add(play);
        home.add(Box.createVerticalGlue());

        content.add(home, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }
}
