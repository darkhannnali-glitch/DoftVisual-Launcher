
package me.doftvisual.launcher;

import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Main {

    static final Color BG = new Color(12, 10, 20);
    static final Color PANEL = new Color(24, 19, 36);
    static final Color PURPLE = new Color(155, 75, 255);
    static final Color TEXT = new Color(240, 235, 255);
    static final Color MUTED = new Color(155, 145, 175);

    static JFrame frame;
    static JPanel content;
    static JButton activeButton;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlatDarkLaf.setup();
            createWindow();
        });
    }

    static void createWindow() {
        frame = new JFrame("DoftVisual Launcher");
        frame.setSize(1100, 700);
        frame.setMinimumSize(new Dimension(850, 550));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(245, 700));
        sidebar.setBackground(PANEL);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(25, 17, 25, 17));

        JLabel logo = new JLabel("DV");
        logo.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 56));
        logo.setForeground(PURPLE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel brand = new JLabel("DOFTVISUAL");
        brand.setForeground(TEXT);
        brand.setFont(new Font("Arial", Font.BOLD, 19));
        brand.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("LAUNCHER");
        subtitle.setForeground(MUTED);
        subtitle.setFont(new Font("Arial", Font.BOLD, 11));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(brand);
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(45));

        addMenu(sidebar, "HOME", "HOME");
        addMenu(sidebar, "VERSIONS", "VERSIONS");
        addMenu(sidebar, "SETTINGS", "SETTINGS");
        addMenu(sidebar, "PROFILE", "PROFILE");
        addMenu(sidebar, "NEWS", "NEWS");
        addMenu(sidebar, "ABOUT", "ABOUT");

        content = new JPanel(new BorderLayout());
        content.setBackground(BG);

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(content, BorderLayout.CENTER);

        showPage("HOME");
        frame.setVisible(true);
    }

    static void addMenu(JPanel sidebar, String name, String page) {
        JButton button = new JButton(name);
        button.setMaximumSize(new Dimension(210, 54));
        button.setPreferredSize(new Dimension(210, 54));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(TEXT);
        button.setBackground(new Color(30, 21, 45));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(0, 20, 0, 0));

        button.addActionListener(e -> {
            if (activeButton != null) {
                activeButton.setBackground(new Color(30, 21, 45));
            }
            activeButton = button;
            button.setBackground(new Color(75, 38, 115));
            showPage(page);
        });

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(10));
    }

    static void showPage(String page) {
        content.removeAll();

        if (page.equals("HOME")) {
            showHome();
        } else if (page.equals("VERSIONS")) {
            showVersions();
        } else if (page.equals("SETTINGS")) {
            showSettings();
        } else if (page.equals("PROFILE")) {
            showProfile();
        } else {
            showSimplePage(page);
        }

        content.revalidate();
        content.repaint();
    }

    static void showHome() {
        JPanel home = new JPanel(new BorderLayout(20, 20));
        home.setBackground(BG);
        home.setBorder(new EmptyBorder(40, 40, 35, 40));

        JPanel hero = new JPanel();
        hero.setBackground(new Color(28, 19, 45));
        hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));
        hero.setBorder(new EmptyBorder(45, 35, 45, 35));

        JLabel welcome = new JLabel("WELCOME TO");
        welcome.setForeground(MUTED);
        welcome.setFont(new Font("Arial", Font.BOLD, 15));

        JLabel title = new JLabel("DoftVisual");
        title.setForeground(TEXT);
        title.setFont(new Font("Arial", Font.BOLD, 48));

        JLabel description = new JLabel(
            "Your Minecraft experience starts here."
        );
        description.setForeground(MUTED);
        description.setFont(new Font("Arial", Font.PLAIN, 15));

        JButton play = new JButton("CHECK MINECRAFT FILES");
        play.setBackground(PURPLE);
        play.setForeground(Color.WHITE);
        play.setFont(new Font("Arial", Font.BOLD, 14));
        play.setFocusPainted(false);
        play.setBorder(new EmptyBorder(16, 25, 16, 25));
        play.setAlignmentX(Component.LEFT_ALIGNMENT);

        play.addActionListener(e -> {
            boolean success = MinecraftInstaller.checkVersion();

            if (success) {
                JOptionPane.showMessageDialog(
                    frame,
                    "Файлы Minecraft успешно проверены!"
                );
            } else {
                JOptionPane.showMessageDialog(
                    frame,
                    MinecraftInstaller.getLastError(),
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        hero.add(welcome);
        hero.add(Box.createVerticalStrut(12));
        hero.add(title);
        hero.add(Box.createVerticalStrut(12));
        hero.add(description);
        hero.add(Box.createVerticalStrut(30));
        hero.add(play);

        JPanel bottom = new JPanel(new GridLayout(1, 2, 20, 0));
        bottom.setBackground(BG);

        bottom.add(createCard(
            "LATEST NEWS",
            "News and updates will appear here."
        ));

        bottom.add(createCard(
            "GAME VERSION",
            "Minecraft 1.21.11"
        ));

        JPanel bottomPanel = new JPanel(new BorderLayout(0, 20));
        bottomPanel.setBackground(BG);
        bottomPanel.add(bottom, BorderLayout.CENTER);

        JLabel footer = new JLabel("DOFTVISUAL LAUNCHER  •  BETA");
        footer.setForeground(MUTED);
        footer.setFont(new Font("Arial", Font.BOLD, 11));
        bottomPanel.add(footer, BorderLayout.SOUTH);

        home.add(hero, BorderLayout.CENTER);
        home.add(bottomPanel, BorderLayout.SOUTH);

        content.add(home, BorderLayout.CENTER);
    }

    static JPanel createCard(String heading, String text) {
        JPanel card = new JPanel();
        card.setBackground(PANEL);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(22, 22, 22, 22));

        JLabel title = new JLabel(heading);
        title.setForeground(PURPLE);
        title.setFont(new Font("Arial", Font.BOLD, 13));

        JLabel description = new JLabel(text);
        description.setForeground(TEXT);
        description.setFont(new Font("Arial", Font.PLAIN, 14));

        card.add(title);
        card.add(Box.createVerticalStrut(12));
        card.add(description);

        return card;
    }

    static void showVersions() {
        JPanel panel = createPagePanel();

        addHeading(panel, "VERSIONS");
        addText(panel, "Minecraft version: 1.21.11");
        addText(panel, "Loader: Vanilla");
        addText(panel, "More versions coming soon.");

        content.add(panel, BorderLayout.CENTER);
    }

    static void showSettings() {
        JPanel panel = createPagePanel();

        addHeading(panel, "SETTINGS");

        JCheckBox fullscreen = new JCheckBox("Fullscreen");
        fullscreen.setForeground(TEXT);
        fullscreen.setBackground(BG);
        panel.add(fullscreen);

        JCheckBox closeLauncher = new JCheckBox("Close launcher after starting");
        closeLauncher.setForeground(TEXT);
        closeLauncher.setBackground(BG);
        panel.add(closeLauncher);

        content.add(panel, BorderLayout.CENTER);
    }

    static void showProfile() {
        JPanel panel = createPagePanel();

        addHeading(panel, "PROFILE");
        addText(panel, "Minecraft account");
        addText(panel, "Official Microsoft authentication is not connected.");

        content.add(panel, BorderLayout.CENTER);
    }

    static void showSimplePage(String name) {
        JPanel panel = createPagePanel();
        addHeading(panel, name);
        addText(panel, "This section is coming soon.");

        content.add(panel, BorderLayout.CENTER);
    }

    static JPanel createPagePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BG);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(40, 40, 40, 40));
        return panel;
    }

    static void addHeading(JPanel panel, String text) {
        JLabel label = new JLabel(text);
        label.setForeground(TEXT);
        label.setFont(new Font("Arial", Font.BOLD, 32));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(label);
        panel.add(Box.createVerticalStrut(25));
    }

    static void addText(JPanel panel, String text) {
        JLabel label = new JLabel(text);
        label.setForeground(MUTED);
        label.setFont(new Font("Arial", Font.PLAIN, 15));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(label);
        panel.add(Box.createVerticalStrut(15));
    }
}
