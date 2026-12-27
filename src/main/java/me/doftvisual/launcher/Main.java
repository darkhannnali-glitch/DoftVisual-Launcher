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
    content.setLayout(new BorderLayout());

    JPanel home = new JPanel(new BorderLayout());
    home.setBackground(new Color(12, 10, 22));
    home.setBorder(BorderFactory.createEmptyBorder(35, 40, 35, 40));

    JPanel top = new JPanel(new BorderLayout());
    top.setOpaque(false);

    JLabel status = new JLabel("● DOFTVISUAL CLIENT");
    status.setForeground(new Color(180, 120, 255));
    status.setFont(new Font("Arial", Font.BOLD, 14));

    JLabel online = new JLabel("● ONLINE");
    online.setForeground(new Color(100, 230, 140));
    online.setFont(new Font("Arial", Font.BOLD, 13));

    top.add(status, BorderLayout.WEST);
    top.add(online, BorderLayout.EAST);

    JPanel center = new JPanel();
    center.setOpaque(false);
    center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

    JLabel welcome = new JLabel("WELCOME BACK");
    welcome.setForeground(Color.LIGHT_GRAY);
    welcome.setFont(new Font("Arial", Font.BOLD, 17));
    welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

    JLabel title = new JLabel("DOFTVISUAL");
    title.setForeground(new Color(170, 95, 255));
    title.setFont(new Font("Arial", Font.BOLD, 58));
    title.setAlignmentX(Component.CENTER_ALIGNMENT);

    JLabel subtitle = new JLabel("YOUR MINECRAFT EXPERIENCE");
    subtitle.setForeground(Color.WHITE);
    subtitle.setFont(new Font("Arial", Font.BOLD, 14));
    subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

    JButton play = new JButton("▶   PLAY");
    play.setAlignmentX(Component.CENTER_ALIGNMENT);
    play.setPreferredSize(new Dimension(260, 60));
    play.setMaximumSize(new Dimension(260, 60));
    play.setBackground(new Color(145, 65, 245));
    play.setForeground(Color.WHITE);
    play.setFont(new Font("Arial", Font.BOLD, 22));
    play.setFocusPainted(false);
    play.setBorderPainted(false);
    play.setCursor(new Cursor(Cursor.HAND_CURSOR));

    play.addActionListener(e ->
        JOptionPane.showMessageDialog(frame,
            "Minecraft launch will be added later.")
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

    JPanel bottom = new JPanel(new BorderLayout());
    bottom.setOpaque(false);

    JLabel version = new JLabel("VERSION 1.21.11");
    version.setForeground(Color.GRAY);

    JLabel motto = new JLabel("PLAY  •  ENJOY  •  BE BETTER");
    motto.setForeground(new Color(170, 120, 220));

    bottom.add(version, BorderLayout.WEST);
    bottom.add(motto, BorderLayout.EAST);

    home.add(top, BorderLayout.NORTH);
    home.add(center, BorderLayout.CENTER);
    home.add(bottom, BorderLayout.SOUTH);

    content.add(home, BorderLayout.CENTER);
    content.revalidate();
    content.repaint();
    }
}
