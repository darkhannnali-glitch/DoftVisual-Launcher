
package me.doftvisual.launcher;

import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.InputStream;

public class Main {

    static final Color BG = new Color(10, 7, 18);
    static final Color PANEL = new Color(24, 17, 38);
    static final Color PURPLE = new Color(165, 75, 255);
    static final Color TEXT = new Color(245, 240, 255);
    static final Color MUTED = new Color(180, 170, 195);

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
        logo.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 58));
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
        home.setBorder(new EmptyBorder(25, 25, 25, 25));

        BackgroundPanel hero = new BackgroundPanel();
        hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));
        hero.setBorder(new EmptyBorder(45, 35, 40, 35));

        JLabel welcome = new JLabel("WELCOME TO DOFTVISUAL");
        welcome.setForeground(new Color(205, 145, 255));
        welcome.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel title = new JLabel("Your game.");
        title.setForeground(TEXT);
        title.setFont(new Font("Arial", Font.BOLD, 46));

        JLabel title2 = new JLabel("Your experience.");
        title2.setForeground(new Color(200, 130, 255));
        title2.setFont(new Font("Arial", Font.BOLD, 38));

        JLabel description = new JLabel(
            "A new way to experience Minecraft."
        );
        description.setForeground(TEXT);
        description.setFont(new Font("Arial", Font.PLAIN, 15));

        GlowButton play = new GlowButton("PREPARE GAME FILES");
        play.setAlignmentX(Component.LEFT_ALIGNMENT);

        play.addActionListener(e -> {
            play.setEnabled(false);
            play.setText("CHECKING...");

            SwingWorker<Boolean, Void> worker =
                new SwingWorker<Boolean, Void>() {

                protected Boolean doInBackground() {
                    return MinecraftInstaller.checkVersion();
                }

                protected void done() {
                    play.setEnabled(true);
                    play.setText("PREPARE GAME FILES");

                    try {
                        if (get()) {
                            JOptionPane.showMessageDialog(
                                frame,
                                "Minecraft files prepared successfully!"
                            );
                        } else {
                            JOptionPane.showMessageDialog(
                                frame,
                                MinecraftInstaller.getLastError(),
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                            );
                        }
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(
                            frame,
                            ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
            };

            worker.execute();
        });

        hero.add(welcome);
        hero.add(Box.createVerticalStrut(25));
        hero.add(title);
        hero.add(title2);
        hero.add(Box.createVerticalStrut(15));
        hero.add(description);
        hero.add(Box.createVerticalStrut(35));
        hero.add(play);

        JPanel cards = new JPanel(new GridLayout(1, 2, 18, 0));
        cards.setBackground(BG);

        cards.add(createCard(
            "LATEST NEWS",
            "Updates coming soon."
        ));

        cards.add(createCard(
            "GAME VERSION",
            "Minecraft 1.21.11"
        ));

        JPanel bottom = new JPanel(new BorderLayout(0, 15));
        bottom.setBackground(BG);
        bottom.add(cards, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "DOFTVISUAL LAUNCHER  |  BETA"
        );
        footer.setForeground(MUTED);
        footer.setFont(new Font("Arial", Font.BOLD, 11));
        bottom.add(footer, BorderLayout.SOUTH);

        home.add(hero, BorderLayout.CENTER);
        home.add(bottom, BorderLayout.SOUTH);

        content.add(home, BorderLayout.CENTER);
    }

    static class BackgroundPanel extends JPanel {

        private BufferedImage background;

        BackgroundPanel() {
            try {
                InputStream input =
                    Main.class.getResourceAsStream("/background.png");

                if (input != null) {
                    background = ImageIO.read(input);
                    input.close();
                }
            } catch (Exception e) {
                System.out.println("Background loading error: " + e);
            }

            setOpaque(false);
        }

        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);

            Graphics2D g = (Graphics2D) graphics.create();

            g.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR
            );

            int w = getWidth();
            int h = getHeight();

            if (background != null) {
                g.drawImage(background, 0, 0, w, h, null);
            } else {
                g.setColor(new Color(35, 15, 55));
                g.fillRect(0, 0, w, h);
            }

            g.setColor(new Color(8, 5, 18, 145));
            g.fillRect(0, 0, w, h);

            g.setColor(new Color(100, 35, 160, 35));
            g.fillRect(0, 0, w, h);

            g.dispose();
        }
    }

    static class GlowButton extends JButton {

    private float glow = 0f;
    private boolean hovered = false;
    private final Timer animation;

    GlowButton(String text) {
        super(text);

        setFont(new Font("Arial", Font.BOLD, 14));
        setForeground(Color.WHITE);
        setPreferredSize(new Dimension(230, 55));
        setMaximumSize(new Dimension(260, 55));
        setBorderPainted(false);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        animation = new Timer(20, e -> {
            if (hovered && glow < 1f) {
                glow = Math.min(1f, glow + 0.08f);
            } else if (!hovered && glow > 0f) {
                glow = Math.max(0f, glow - 0.08f);
            }

            repaint();

            if ((hovered && glow >= 1f)
                    || (!hovered && glow <= 0f)) {
                animation.stop();
            }
        });

        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                hovered = true;
                animation.start();
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                hovered = false;
                animation.start();
            }
        });
    }

    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();

        g.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int w = getWidth();
        int h = getHeight();

        int alpha = (int) (35 + glow * 100);

        // Фиолетовое свечение
        for (int i = 3; i >= 0; i--) {
            g.setColor(new Color(
                165, 75, 255,
                Math.max(0, alpha - i * 18)
            ));

            g.fillRoundRect(
                5 - i * 2,
                5 - i * 2,
                w - 10 + i * 4,
                h - 10 + i * 4,
                20 + i * 4,
                20 + i * 4
            );
        }

        // Градиент кнопки
        GradientPaint gradient = new GradientPaint(
            0, 0,
            new Color(
                190 + (int)(glow * 25),
                100 + (int)(glow * 25),
                255
            ),
            w, h,
            new Color(105, 40, 205)
        );

        g.setPaint(gradient);
        g.fillRoundRect(5, 5, w - 10, h - 10, 18, 18);

        // Текст
        g.setFont(getFont());
        g.setColor(isEnabled()
            ? Color.WHITE
            : new Color(190, 180, 200));

        FontMetrics fm = g.getFontMetrics();

        int textX = (w - fm.stringWidth(getText())) / 2;
        int textY = (h - fm.getHeight()) / 2
                    + fm.getAscent();

        g.drawString(getText(), textX, textY);

        g.dispose();
    }
    }

        GlowButton(String text) {
            super(text);
            setFont(new Font("Arial", Font.BOLD, 14));
            setForeground(Color.WHITE);
            setPreferredSize(new Dimension(230, 55));
            setMaximumSize(new Dimension(260, 55));
            setBorderPainted(false);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();

            g.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();
            int h = getHeight();

            g.setColor(new Color(155, 75, 255, 65));
            g.fillRoundRect(0, 0, w, h, 18, 18);

            GradientPaint gradient = new GradientPaint(
                0, 0, new Color(190, 100, 255),
                w, h, new Color(105, 40, 205)
            );

            g.setPaint(gradient);
            g.fillRoundRect(5, 5, w - 10, h - 10, 15, 15);

            g.dispose();
            super.paintComponent(graphics);
        }
    }

    static JPanel createCard(String heading, String description) {
        JPanel card = new JPanel();
        card.setBackground(PANEL);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(22, 22, 22, 22));

        JLabel title = new JLabel(heading);
        title.setForeground(PURPLE);
        title.setFont(new Font("Arial", Font.BOLD, 13));

        JLabel text = new JLabel(description);
        text.setForeground(TEXT);
        text.setFont(new Font("Arial", Font.PLAIN, 14));

        card.add(title);
        card.add(Box.createVerticalStrut(12));
        card.add(text);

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

        JCheckBox closeLauncher =
            new JCheckBox("Close launcher after starting");
        closeLauncher.setForeground(TEXT);
        closeLauncher.setBackground(BG);
        panel.add(closeLauncher);

        content.add(panel, BorderLayout.CENTER);
    }

    static void showProfile() {
        JPanel panel = createPagePanel();
        addHeading(panel, "PROFILE");
        addText(panel, "Minecraft account");
        addText(panel, "Microsoft authentication is not connected.");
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
        panel.add(label);
        panel.add(Box.createVerticalStrut(25));
    }

    static void addText(JPanel panel, String text) {
        JLabel label = new JLabel(text);
        label.setForeground(MUTED);
        label.setFont(new Font("Arial", Font.PLAIN, 15));
        panel.add(label);
        panel.add(Box.createVerticalStrut(15));
    }
}
