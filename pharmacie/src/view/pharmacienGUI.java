package view;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class pharmacienGUI extends JFrame {

    private JPanel leftPanel;
    private JPanel rightPanel;
    private JLabel titleLabel;
    private JButton btnConsulterClients;
    private JButton btnConsulterMedicaments;
    private JButton btnGererOrdonnances;
    private JButton btnDeconnecter;
    private JButton btnAProposPharmacien;

    public pharmacienGUI() {
        // Cadre principal avec bordure
        JPanel contentPane = new JPanel(new BorderLayout());
        contentPane.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 102), 4));
        setContentPane(contentPane);

        setTitle("Interface Pharmacien");
        setIconImage(new ImageIcon("images/pict.png").getImage());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===================== PANNEAU GAUCHE =====================
        leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(new Color(245, 245, 245));
        leftPanel.setPreferredSize(new Dimension(400, 600));

        titleLabel = new JLabel("Pharmacien Interface");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        titleLabel.setForeground(new Color(0, 102, 102));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(Box.createVerticalStrut(40));
        leftPanel.add(titleLabel);
        leftPanel.add(Box.createVerticalStrut(40));

        // Boutons
        btnConsulterClients = new JButton("Consulter les clients");
        btnConsulterMedicaments = new JButton("Consulter les médicaments");
        btnGererOrdonnances = new JButton("Gérer les ordonnances");
        btnDeconnecter = new JButton("Déconnexion");
        btnAProposPharmacien = new JButton("À propos du pharmacien");

        // Personnalisation
        customizeButton(btnConsulterClients);
        customizeButton(btnConsulterMedicaments);
        customizeButton(btnGererOrdonnances);
        customizeButton(btnDeconnecter);
        customizeButton(btnAProposPharmacien);

        // Ajout des boutons
        leftPanel.add(btnConsulterClients);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(btnConsulterMedicaments);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(btnGererOrdonnances);
        leftPanel.add(Box.createVerticalStrut(30));
        leftPanel.add(btnDeconnecter);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(btnAProposPharmacien);

        add(leftPanel, BorderLayout.WEST);

        // ===================== PANNEAU DROIT =====================
        rightPanel = new JPanel();
        rightPanel.setBackground(new Color(0, 102, 102));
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
        btnConsulterClients.addActionListener(e ->
                {
                        dispose();
                        new conClient();
                });
        btnConsulterMedicaments.addActionListener(e ->
        {   dispose();
            new conMed();
        });
        btnGererOrdonnances.addActionListener(e ->
        {

                dispose();
                new gestionOrd();
        });
        btnDeconnecter.addActionListener(e -> {
            dispose();
            new Login().setVisible(true);
        });
        btnAProposPharmacien.addActionListener(e -> new AboutPharmacienWindow().setVisible(true));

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

    private class AboutPharmacienWindow extends JFrame {
        public AboutPharmacienWindow() {
            setTitle("À propos de la Partie Pharmacien");
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JPanel panel = new JPanel();
            panel.setLayout(new BorderLayout());

            JTextArea textArea = new JTextArea();
            textArea.setText("Partie Pharmacien :\n\n"
                    + " Consulter les clients et leurs crédits respectifs : Cette fonction permet au pharmacien de visualiser les informations des clients, "
                    + "y compris leurs crédits disponibles.\n\n"
                    + " Consulter les médicaments et leurs stocks respectifs : Le pharmacien peut vérifier la disponibilité des médicaments "
                    + "et leurs quantités en stock.\n\n"
                    + " Gérer les ordonnances : Cette fonction permet de traiter les ordonnances des clients, "
                    + "de vérifier leur validité et de mettre à jour les informations associées.\n\n"
                    + " Rechercher un médicament : Le pharmacien peut effectuer des recherches rapides pour trouver des médicaments spécifiques "
                    + "dans le système.\n\n"
                    + "Ces fonctionnalités permettent au pharmacien d'assurer un service client efficace et une gestion précise des médicaments.");

            textArea.setEditable(false);
            textArea.setFont(new Font("Segoe UI", Font.PLAIN, 20));
            textArea.setBackground(new Color(245, 245, 245));
            textArea.setCaretColor(Color.BLACK);
            textArea.setWrapStyleWord(true);
            textArea.setLineWrap(true);

            JScrollPane scrollPane = new JScrollPane(textArea);
            panel.add(scrollPane, BorderLayout.CENTER);

            JButton okButton = new JButton("OK");
            okButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
            okButton.setBackground(new Color(0, 102, 102));
            okButton.setForeground(Color.WHITE);

            okButton.addActionListener(e -> dispose());

            JPanel buttonPanel = new JPanel();
            buttonPanel.add(okButton);
            panel.add(buttonPanel, BorderLayout.SOUTH);

            setContentPane(panel);
            pack();
            setLocationRelativeTo(null);
            setSize(650, 550);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(pharmacienGUI::new);
    }
}