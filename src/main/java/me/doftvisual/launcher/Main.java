
package me.doftvisual.launcher;

import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class Main {

    static final Color BG = new Color(12, 10, 20);
    static final Color PANEL = new Color(24, 19, 36);
    static final Color PURPLE = new Color(155, 75, 255);
    static final Color WHITE = new Color(245, 240, 255);

    static JFrame frame;
    static JPanel content;
    static String playerName = "";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlatDarkLaf.setup();
            createWindow();
        });
    }

    static void createWindow() {
        frame = new JFrame("DoftVisual Launcher");
        frame.setSize(1150, 720);
        frame.setMinimumSize(new Dimension(950, 620));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setBackground(PANEL);
        sidebar.setPreferredSize(new Dimension(245, 0));
sidebar.setBackground(new Color(17, 13, 29));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new CompoundBorder(
    new MatteBorder(0, 0, 0, 1, new Color(75, 42, 110)),
    new EmptyBorder(30, 18, 25, 18)
));

        JLabel logo = new JLabel("DV");
logo.setForeground(new Color(190, 65, 255));
logo.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 56));
logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        
        JLabel brand = new JLabel("DOFTVISUAL");
brand.setForeground(new Color(220, 205, 255));
brand.setFont(new Font("Arial", Font.BOLD, 19));
brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        

        sidebar.add(logo);
        sidebar.add(brand);
        JLabel subBrand = new JLabel("LAUNCHER");
subBrand.setForeground(new Color(145, 110, 190));
subBrand.setFont(new Font("Arial", Font.BOLD, 11));
subBrand.setAlignmentX(Component.LEFT_ALIGNMENT);
sidebar.add(subBrand);
        sidebar.add(Box.createVerticalStrut(50));

        addMenu(sidebar, "HOME");
        addMenu(sidebar, "VERSIONS");
        addMenu(sidebar, "SETTINGS");
        addMenu(sidebar, "PROFILE");
        addMenu(sidebar, "NEWS");
addMenu(sidebar, "ABOUT");

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("DOFTVISUAL  •  2026");
        footer.setForeground(Color.GRAY);
        sidebar.add(footer);

        content = new JPanel(new BorderLayout());
        content.setBackground(BG);

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(content, BorderLayout.CENTER);

        showHome();
        frame.setVisible(true);
    }

    static void addMenu(JPanel panel, String name) {
        JButton b = new JButton("   " + name);
        b.setMaximumSize(new Dimension(210, 54));
b.setPreferredSize(new Dimension(210, 54));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setFont(new Font("Arial", Font.BOLD, 15));
        b.setForeground(WHITE);
        b.setBackground(new Color(30, 21, 45));
        b.setBorder(new EmptyBorder(12, 10, 12, 10));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));

        b.addActionListener(e -> showPage(name));

        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b.setBackground(new Color(55, 32, 82));
            }
            public void mouseExited(MouseEvent e) {
                b.setBackground(PANEL);
            }
        });

        panel.add(b);
        panel.add(Box.createVerticalStrut(10));
    }

    static void showPage(String name) {
        content.removeAll();

        if (name.equals("HOME")) {
            showHome();
            return;
        }

        JPanel page = new JPanel();
        page.setBackground(BG);
        page.setBorder(new EmptyBorder(40, 40, 40, 40));
        page.setLayout(new BoxLayout(page, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(name);
        title.setForeground(PURPLE);
        title.setFont(new Font("Arial", Font.BOLD, 34));
        page.add(title);
        page.add(Box.createVerticalStrut(30));

        if (name.equals("PROFILE")) {
            JLabel label = new JLabel("PLAYER NICKNAME");
            label.setForeground(WHITE);
            page.add(label);
            page.add(Box.createVerticalStrut(10));

            JTextField input = new JTextField(playerName, 20);
            input.setMaximumSize(new Dimension(350, 45));
            page.add(input);
            page.add(Box.createVerticalStrut(15));

            JButton save = new JButton("SAVE NICKNAME");
            save.addActionListener(e -> {
                playerName = input.getText().trim();
                JOptionPane.showMessageDialog(frame,
                    playerName.isEmpty() ? "Enter a nickname first." :
                    "Nickname saved: " + playerName);
            });
            page.add(save);

        } else if (name.equals("VERSIONS")) {
            JLabel label = new JLabel("MINECRAFT VERSION");
            label.setForeground(WHITE);
            page.add(label);

            JComboBox<String> versions = new JComboBox<>(
                new String[]{"1.21.11", "1.21.4", "1.20.1", "1.16.5"});
            versions.setMaximumSize(new Dimension(300, 40));
            page.add(versions);

            page.add(Box.createVerticalStrut(20));
            JLabel loader = new JLabel("MOD LOADER");
            loader.setForeground(WHITE);
            page.add(loader);

            JComboBox<String> loaders = new JComboBox<>(
                new String[]{"Fabric", "Vanilla"});
            loaders.setMaximumSize(new Dimension(300, 40));
            page.add(loaders);

        } else if (name.equals("SETTINGS")) {
            JCheckBox music = new JCheckBox("Enable launcher sounds");
            JCheckBox updates = new JCheckBox("Check for updates");
            music.setOpaque(false);
            updates.setOpaque(false);
            music.setForeground(WHITE);
            updates.setForeground(WHITE);
            updates.setSelected(true);
            page.add(music);
            page.add(updates);
        }

        content.add(page, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }

    static void showHome() {
        content.removeAll();

        JPanel home = new JPanel(new BorderLayout(20, 20));
        home.setBackground(BG);
        home.setBorder(new EmptyBorder(30, 35, 30, 35));

        JLabel top = new JLabel("DOFTVISUAL  /  HOME");
        top.setForeground(PURPLE);
        top.setFont(new Font("Arial", Font.BOLD, 15));
        home.add(top, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setBackground(PANEL);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(new CompoundBorder(
            new LineBorder(new Color(75, 42, 110), 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel title = new JLabel("MINECRAFT WORLD");
        title.setForeground(WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("YOUR ADVENTURE STARTS HERE");
        subtitle.setForeground(PURPLE);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel characters = new CharacterPanel();
        characters.setPreferredSize(new Dimension(650, 260));
        characters.setMaximumSize(new Dimension(700, 260));
        characters.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel player = new JLabel(
            playerName.isEmpty() ? "PLAYER: NOT SET" : "PLAYER: " + playerName
        );
        player.setForeground(WHITE);
        player.setFont(new Font("Arial", Font.BOLD, 15));
        player.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton play = new JButton("▶   PLAY");
        play.setBackground(PURPLE);
        play.setForeground(Color.WHITE);
        play.setFont(new Font("Arial", Font.BOLD, 23));
        play.setFocusPainted(false);
        play.setBorder(new EmptyBorder(15, 65, 15, 65));
        play.setAlignmentX(Component.CENTER_ALIGNMENT);
        play.setCursor(new Cursor(Cursor.HAND_CURSOR));

        play.addActionListener(e -> {
    play.setEnabled(false);
    play.setText("ПОДГОТОВКА...");

    new Thread(() -> {
        boolean success = MinecraftInstaller.checkVersion();

        javax.swing.SwingUtilities.invokeLater(() -> {
            play.setEnabled(true);
            play.setText("PLAY");

            if (success) {
                JOptionPane.showMessageDialog(
                    frame,
                    "Файлы Minecraft успешно проверены!",
                    "DoftVisual Launcher",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                    frame,
                    "Не удалось подготовить Minecraft:\n"
                        + MinecraftInstaller.getLastError(),
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }).start();
});

        play.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                play.setBackground(new Color(185, 110, 255));
            }
            public void mouseExited(MouseEvent e) {
                play.setBackground(PURPLE);
            }
        });

        center.add(Box.createVerticalGlue());
        center.add(title);
        center.add(Box.createVerticalStrut(8));
        center.add(subtitle);
        center.add(Box.createVerticalStrut(20));
        center.add(characters);
        center.add(Box.createVerticalStrut(15));
        center.add(player);
        center.add(Box.createVerticalStrut(20));
        center.add(play);
        center.add(Box.createVerticalGlue());

        home.add(center, BorderLayout.CENTER);

        JLabel bottom = new JLabel("DOFTVISUAL LAUNCHER  •  MINECRAFT");
        bottom.setForeground(Color.GRAY);
        home.add(bottom, BorderLayout.SOUTH);

        content.add(home, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }

    static class CharacterPanel extends JPanel {
        CharacterPanel() {
            setOpaque(false);
        }

        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();

            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

            g.setColor(new Color(35, 20, 55));
            g.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

            g.setColor(new Color(100, 50, 160));
            g.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 25, 25);

            // Steve
            drawCharacter(g, 90, 65, new Color(35, 120, 190),
                new Color(190, 130, 90));

            // Alex
            drawCharacter(g, 230, 65, new Color(40, 160, 90),
                new Color(210, 150, 100));

            // Creeper
            g.setColor(new Color(40, 180, 70));
            g.fillRect(410, 105, 65, 90);
            g.setColor(Color.BLACK);
            g.fillRect(422, 125, 12, 12);
            g.fillRect(450, 125, 12, 12);
            g.fillRect(435, 145, 15, 28);

            // Enderman
            g.setColor(new Color(15, 10, 25));
            g.fillRect(535, 75, 35, 120);
            g.fillRect(525, 35, 55, 55);
            g.setColor(new Color(200, 70, 255));
            g.fillRect(535, 55, 12, 6);
            g.fillRect(557, 55, 12, 6);

            g.dispose();
        }

        void drawCharacter(Graphics2D g, int x, int y,
                           Color clothes, Color skin) {
            g.setColor(skin);
            g.fillRect(x, y, 65, 65);

            g.setColor(new Color(80, 45, 25));
            g.fillRect(x, y, 65, 17);

            g.setColor(Color.BLACK);
            g.fillRect(x+14, y+27, 9, 9);
            g.fillRect(x+43, y+27, 9, 9);

            g.setColor(clothes);
            g.fillRect(x, y+65, 65, 65);

            g.setColor(new Color(35, 30, 55));
            g.fillRect(x+5, y+130, 24, 45);
            g.fillRect(x+37, y+130, 24, 45);
        }
    }
}
