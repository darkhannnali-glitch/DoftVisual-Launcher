package me.doftvisual.launcher;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("DoftVisual Launcher");
            frame.setSize(900, 550);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.getContentPane().setBackground(Color.BLACK);

            JLabel title = new JLabel("DOFTVISUAL", SwingConstants.CENTER);
            title.setForeground(Color.WHITE);
            title.setFont(new Font("Arial", Font.BOLD, 38));

            JButton play = new JButton("PLAY");
            play.setFont(new Font("Arial", Font.BOLD, 22));

            frame.setLayout(new BorderLayout());
            frame.add(title, BorderLayout.CENTER);
            frame.add(play, BorderLayout.SOUTH);

            frame.setVisible(true);
        });
    }
}
