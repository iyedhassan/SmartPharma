package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class adminGUI extends JFrame {

    private JPanel leftPanel;
    private JPanel rightPanel;
    private JLabel titleLabel;
    private JButton btnGestionClients;
    private JButton btnGestionMedicaments;
    private JButton btnGestionStock;
    private JButton btnDeconnecter;
    private JButton btnAProposAdmin;

    public adminGUI() {
        // Cadre principal avec bordure
        JPanel contentPane = new JPanel(new BorderLayout());
        contentPane.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 102), 4));  // Cadre
        setContentPane(contentPane);

        setTitle("Interface Administrateur");
        setIconImage(new ImageIcon("pict.png").getImage());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===================== PANNEAU GAUCHE =====================
        leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(new Color(245, 245, 245));
        leftPanel.setPreferredSize(new Dimension(400, 600));

        titleLabel = new JLabel("Admin Interface");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        titleLabel.setForeground(new Color(0, 102, 102));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(Box.createVerticalStrut(40));
        leftPanel.add(titleLabel);
        leftPanel.add(Box.createVerticalStrut(40));

        // Boutons
        btnGestionClients = new JButton("Gestion des clients");
        btnGestionMedicaments = new JButton("Gestion des médicaments");
        btnGestionStock = new JButton("Gestion du stock");
        btnDeconnecter = new JButton("Déconnexion");
        btnAProposAdmin = new JButton("À propos de l'admin");

        // Personnalisation
        customizeButton(btnGestionClients);
        customizeButton(btnGestionMedicaments);
        customizeButton(btnGestionStock);
        customizeButton(btnDeconnecter);
        customizeButton(btnAProposAdmin);

        // Ajout des boutons
        leftPanel.add(btnGestionClients);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(btnGestionMedicaments);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(btnGestionStock);
        leftPanel.add(Box.createVerticalStrut(30));
        leftPanel.add(btnDeconnecter);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(btnAProposAdmin);

        add(leftPanel, BorderLayout.WEST);

        // ===================== PANNEAU DROIT =====================
        rightPanel = new JPanel();
        rightPanel.setBackground(new Color(0, 102, 102)); // ➕ Couleur douce en fond
        rightPanel.setLayout(new GridBagLayout());
        rightPanel.setPreferredSize(new Dimension(600, 600));

        try {
            ImageIcon icon = new ImageIcon("images/bg4.jpeg");
            Image scaledImage = icon.getImage().getScaledInstance(500, 500, Image.SCALE_SMOOTH);
            JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));
            rightPanel.add(imageLabel);
        } catch (Exception e) {
            rightPanel.add(new JLabel("Image non trouvée", SwingConstants.CENTER));
        }

        add(rightPanel, BorderLayout.CENTER);

        // ===================== ACTIONS =====================
        btnGestionClients.addActionListener(e ->

        {
            dispose();
            new gestionClient().setVisible(true);
        });
        btnGestionMedicaments.addActionListener(e -> {
            dispose();
            new gestionMed().setVisible(true);
        });
        btnGestionStock.addActionListener(e -> {
                    dispose();

                    new GestionStock().setVisible(true);

        });

        btnDeconnecter.addActionListener(e -> {
            dispose();
            new Login().setVisible(true);
        });
        btnAProposAdmin.addActionListener(e -> new AboutAdminWindow().setVisible(true));

        setVisible(true);
    }

    private void customizeButton(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(new Color(0, 102, 102));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(300, 40));
        button.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 102), 2));

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(new Color(0, 120, 120));
            }

            public void mouseExited(MouseEvent evt) {
                button.setBackground(new Color(0, 102, 102));
            }
        });
    }

    private class AboutAdminWindow extends JFrame {
        public AboutAdminWindow() {
            setTitle("À propos de l'admin");
            setSize(500, 300);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);

            JTextArea textArea = new JTextArea(
                    "Partie Administrateur :\n\n" +
                            "• Gérer les clients.\n" +
                            "• Gérer les médicaments.\n" +
                            "• Gérer le stock d'un médicament."
            );
            textArea.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            textArea.setWrapStyleWord(true);
            textArea.setLineWrap(true);
            textArea.setEditable(false);
            textArea.setBackground(Color.WHITE);
            textArea.setMargin(new Insets(15, 15, 15, 15));

            add(new JScrollPane(textArea), BorderLayout.CENTER);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(adminGUI::new);
    }
}
