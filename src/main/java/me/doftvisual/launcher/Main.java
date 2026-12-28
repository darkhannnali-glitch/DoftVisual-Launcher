
package me.doftvisual.launcher;

import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.*;
import java.io.InputStream;

public class Main {

    static final Color BG = new Color(10, 7, 18);
    static final Color PANEL = new Color(24, 17, 38);
    static final Color PURPLE = new Color(155, 75, 255);
    static final Color TEXT = new Color(240, 230, 255);

    JFrame frame;
    JPanel content;
    CardLayout cardLayout;
    JButton activeButton;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlatDarkLaf.setup();
            new Main().show();
        });
    }

    void show() {
        frame = new JFrame("DoftVisual Launcher");
        frame.setSize(1100, 680);
        frame.setMinimumSize(new Dimension(900, 580));
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        frame.add(createSidebar(), BorderLayout.WEST);

        cardLayout = new CardLayout();
        content = new JPanel(cardLayout);
        content.setBackground(BG);

        content.add(createHome(), "HOME");
        content.add(createPage("VERSIONS", "Minecraft versions", "Manage your game versions."), "VERSIONS");
        content.add(createPage("SETTINGS", "Launcher settings", "Customize your launcher."), "SETTINGS");
        content.add(createPage("PROFILE", "Your profile", "Your player profile."), "PROFILE");
        content.add(createPage("NEWS", "Latest news", "News will appear here."), "NEWS");
        content.add(createPage("ABOUT", "About DoftVisual", "DoftVisual Launcher"), "ABOUT");

        frame.add(content, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    JPanel createSidebar() {
        JPanel side = new JPanel();
        side.setPreferredSize(new Dimension(220, 0));
        side.setBackground(new Color(13, 8, 23));
        side.setBorder(new EmptyBorder(25, 12, 20, 12));
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("DV");
        logo.setFont(new Font("Arial", Font.BOLD, 38));
        logo.setForeground(PURPLE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("DOFTVISUAL");
        subtitle.setForeground(new Color(180, 155, 210));
        subtitle.setFont(new Font("Arial", Font.BOLD, 11));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        side.add(logo);
        side.add(Box.createVerticalStrut(5));
        side.add(subtitle);
        side.add(Box.createVerticalStrut(45));

        addMenuButton(side, "⌂", "HOME");
        addMenuButton(side, "◇", "VERSIONS");
        addMenuButton(side, "⚙", "SETTINGS");
        addMenuButton(side, "♙", "PROFILE");
        addMenuButton(side, "▤", "NEWS");
        addMenuButton(side, "ⓘ", "ABOUT");

        side.add(Box.createVerticalGlue());

        JLabel version = new JLabel("DOFTVISUAL  •  1.0");
        version.setForeground(new Color(135, 115, 160));
        version.setFont(new Font("Arial", Font.PLAIN, 10));
        version.setAlignmentX(Component.CENTER_ALIGNMENT);

        side.add(version);

        return side;
    }

    void addMenuButton(JPanel side, String icon, String name) {
        JButton button = new JButton(icon + "     " + name);

        button.setMaximumSize(new Dimension(195, 48));
        button.setPreferredSize(new Dimension(195, 48));
        button.setMinimumSize(new Dimension(195, 48));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setForeground(TEXT);
        button.setBackground(PANEL);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 17, 10, 10));
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> {
            cardLayout.show(content, name);
            setActiveButton(button);
        });

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (button != activeButton) {
                    button.setBackground(new Color(48, 29, 70));
                }
            }

            public void mouseExited(MouseEvent e) {
                if (button != activeButton) {
                    button.setBackground(PANEL);
                }
            }
        });

        side.add(button);
        side.add(Box.createVerticalStrut(9));

        if (name.equals("HOME")) {
            setActiveButton(button);
        }
    }

    void setActiveButton(JButton button) {
        if (activeButton != null) {
            activeButton.setBackground(PANEL);
            activeButton.setForeground(TEXT);
        }

        activeButton = button;
        activeButton.setBackground(new Color(105, 35, 190));
        activeButton.setForeground(Color.WHITE);
    }

    JPanel createHome() {
        JPanel home = new BackgroundPanel();
        home.setLayout(new BorderLayout());
        home.setBorder(new EmptyBorder(45, 45, 35, 45));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel welcome = new JLabel("WELCOME TO DOFTVISUAL");
        welcome.setForeground(TEXT);
        welcome.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel status = new JLabel("YOUR GAME. YOUR EXPERIENCE.");
        status.setForeground(new Color(190, 140, 255));
        status.setFont(new Font("Arial", Font.PLAIN, 11));

        top.add(welcome, BorderLayout.NORTH);
        top.add(status, BorderLayout.SOUTH);

        home.add(top, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        center.add(Box.createVerticalGlue());

        JLabel title = new JLabel("DOFTVISUAL");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 48));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel("A new way to experience Minecraft.");
        description.setForeground(new Color(230, 210, 255));
        description.setFont(new Font("Arial", Font.PLAIN, 15));
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        GlowButton play = new GlowButton("▶   PREPARE GAME FILES");
        play.setAlignmentX(Component.CENTER_ALIGNMENT);
        play.setPreferredSize(new Dimension(270, 58));
        play.setMaximumSize(new Dimension(270, 58));

        play.addActionListener(e -> JOptionPane.showMessageDialog(
                frame,
                "This is the launcher interface demo.\nGame launching is not configured yet.",
                "DoftVisual",
                JOptionPane.INFORMATION_MESSAGE
        ));

        center.add(title);
        center.add(Box.createVerticalStrut(12));
        center.add(description);
        center.add(Box.createVerticalStrut(35));
        center.add(play);
        center.add(Box.createVerticalGlue());

        home.add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new GridLayout(1, 2, 15, 0));
        bottom.setOpaque(false);
        bottom.setPreferredSize(new Dimension(0, 95));

        bottom.add(createInfoCard("◈   LATEST NEWS", "Welcome to DoftVisual!"));
        bottom.add(createInfoCard("◆   GAME VERSION", "Minecraft 1.21.11"));

        home.add(bottom, BorderLayout.SOUTH);

        return home;
    }

    JPanel createInfoCard(String heading, String value) {
        JPanel card = new JPanel();
        card.setBackground(new Color(25, 17, 40, 230));
        card.setBorder(new EmptyBorder(15, 18, 15, 18));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel h = new JLabel(heading);
        h.setForeground(PURPLE);
        h.setFont(new Font("Arial", Font.BOLD, 11));

        JLabel v = new JLabel(value);
        v.setForeground(TEXT);
        v.setFont(new Font("Arial", Font.PLAIN, 14));

        card.add(h);
        card.add(Box.createVerticalStrut(10));
        card.add(v);

        return card;
    }

    JPanel createPage(String heading, String title, String description) {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BG);
        page.setBorder(new EmptyBorder(45, 45, 45, 45));

        JLabel top = new JLabel(heading);
        top.setForeground(PURPLE);
        top.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JLabel name = new JLabel(title);
        name.setForeground(TEXT);
        name.setFont(new Font("Arial", Font.BOLD, 32));
        name.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel info = new JLabel(description);
        info.setForeground(Color.LIGHT_GRAY);
        info.setFont(new Font("Arial", Font.PLAIN, 15));
        info.setAlignmentX(Component.LEFT_ALIGNMENT);

        center.add(Box.createVerticalGlue());
        center.add(name);
        center.add(Box.createVerticalStrut(12));
        center.add(info);
        center.add(Box.createVerticalGlue());

        page.add(top, BorderLayout.NORTH);
        page.add(center, BorderLayout.CENTER);

        return page;
    }

    static class BackgroundPanel extends JPanel {

        private Image background;

        BackgroundPanel() {
            setOpaque(true);

            try (InputStream stream =
                    Main.class.getResourceAsStream("/background.png")) {

                if (stream != null) {
                    background = ImageIO.read(stream);
                } else {
                    System.out.println("background.png not found!");
                }

            } catch (Exception e) {
                System.out.println("Cannot load background: " + e.getMessage());
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            if (background != null) {
                g2.drawImage(background, 0, 0,
                        getWidth(), getHeight(), this);
            } else {
                g2.setColor(BG);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }

            g2.setColor(new Color(10, 5, 20, 100));
            g2.fillRect(0, 0, getWidth(), getHeight());

            g2.dispose();
        }
    }

    static class GlowButton extends JButton {

        private float glow = 0f;
        private Timer animation = null;

        GlowButton(String text) {
            super(text);

            setForeground(Color.WHITE);
            setFont(new Font("Arial", Font.BOLD, 13));
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    animate(true);
                }

                public void mouseExited(MouseEvent e) {
                    animate(false);
                }
            });
        }

        private void animate(boolean entering) {
            if (animation != null && animation.isRunning()) {
                animation.stop();
            }

            animation = new Timer(20, e -> {
                if (entering) {
                    glow = Math.min(1f, glow + 0.08f);
                } else {
                    glow = Math.max(0f, glow - 0.08f);
                }

                repaint();

                if ((entering && glow >= 1f) ||
                        (!entering && glow <= 0f)) {
                    ((Timer) e.getSource()).stop();
                }
            });

            animation.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int alpha = 35 + (int) (glow * 100);

            g2.setColor(new Color(155, 75, 255, alpha));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);

            g2.setPaint(new GradientPaint(
                    0, 0, new Color(180, 90, 255),
                    getWidth(), getHeight(), new Color(105, 40, 200)
            ));

            g2.fillRoundRect(2, 2,
                    getWidth() - 4, getHeight() - 4, 14, 14);

            g2.dispose();
            super.paintComponent(g);
        }
    }
}
