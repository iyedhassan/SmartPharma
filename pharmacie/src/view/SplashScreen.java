package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SplashScreen extends JFrame {

    public SplashScreen() {
        setTitle("ISIMG Pharmacy");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        GradientPanel splashPanel = new GradientPanel();
        splashPanel.setLayout(null);
        splashPanel.setBounds(0, 0, 800, 500);

        // Scaled splash image
        ImageIcon originalIcon = new ImageIcon("C:\\Users\\NET GO\\pharmacie\\images\\656923-fond-de-pharmacie-avec-medecin-tenant-un-sac-de-medecine-vectoriel.jpg");
        Image scaledImg = originalIcon.getImage().getScaledInstance(800, 300, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaledImg));
        imageLabel.setBounds(0, 0, 800, 300);
        splashPanel.add(imageLabel);

        // Title label
        JLabel titleLabel = new JLabel("Bienvenue chez ISIMG Pharmacy");
        titleLabel.setFont(new Font("Showcard Gothic", Font.PLAIN, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(180, 320, 500, 30);
        splashPanel.add(titleLabel);

        // Start button
        JButton startButton = createStyledButton("Commencer");
        startButton.setBounds(150, 380, 200, 40);
        startButton.addActionListener(e -> {
            new Login(); // Lancer la page de connexion
            dispose();
        });
        splashPanel.add(startButton);

        // About button
        JButton aboutButton = createStyledButton("À propos");
        aboutButton.setBounds(450, 380, 200, 40);
        aboutButton.addActionListener(e -> {
            new AboutWindow(); // Affiche une vraie fenêtre About
        });

        splashPanel.add(aboutButton);

        add(splashPanel);
        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(0, 102, 102));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(0, 120, 120));
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(0, 102, 102));
            }
        });

        return button;
    }

    class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            GradientPaint gp = new GradientPaint(0, 0, new Color(0, 102, 102), 0, getHeight(), new Color(0, 153, 153));
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    public static void main(String[] args) {
        new SplashScreen();
    }
}
