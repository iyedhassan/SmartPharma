package view;

import javax.swing.*;
import Controller.SignUpC;
import model.beans.utilisateur;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;

public class SignUp extends JFrame {
    private JPanel leftPanel;
    private JPanel rightPanel;
    private JPanel dividerPanel;
    private JLabel tLabel;
    private JLabel nLabel;
    private JTextField nT;
    private JLabel npLabel;
    private JTextField npT;
    private JLabel typeLabel;
    private JComboBox<String> type;
    private JLabel idLabel;
    private JTextField idT;
    private JLabel passwordL;
    private JPasswordField passwordF;
    private JButton signB;
    private JButton retourB;
    private JLabel loginL;

    public SignUp() {
        setTitle("Inscription");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setIconImage(new ImageIcon("images/pict.png").getImage());
        setLayout(new BorderLayout());

        // Left Panel with Form
        leftPanel = new JPanel();
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        leftPanel.setPreferredSize(new Dimension(500, 600));

        // Titre
        tLabel = new JLabel("Inscription");
        tLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        tLabel.setForeground(new Color(0, 102, 102));
        tLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(tLabel);
        leftPanel.add(Box.createVerticalStrut(20));

        // Champs
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 16);
        Font textFont = new Font("Segoe UI", Font.PLAIN, 14);

        nLabel = new JLabel("Nom");
        nLabel.setFont(labelFont);
        nLabel.setForeground(new Color(0, 102, 102));
        nT = new JTextField("Entrez votre nom");
        nT.setFont(textFont);
        nT.setMaximumSize(new Dimension(300, 40));
        nT.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        nT.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (nT.getText().equals("Entrez votre nom")) {
                    nT.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (nT.getText().isEmpty()) {
                    nT.setText("Entrez votre nom");
                }
            }
        });

        npLabel = new JLabel("Prénom");
        npLabel.setFont(labelFont);
        npLabel.setForeground(new Color(0, 102, 102));
        npT = new JTextField("Entrez votre prénom");
        npT.setFont(textFont);
        npT.setMaximumSize(new Dimension(300, 40));
        npT.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        npT.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (npT.getText().equals("Entrez votre prénom")) {
                    npT.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (npT.getText().isEmpty()) {
                    npT.setText("Entrez votre prénom");
                }
            }
        });

        typeLabel = new JLabel("Type");
        typeLabel.setFont(labelFont);
        typeLabel.setForeground(new Color(0, 102, 102));
        String[] typeOptions = {"Pharmacien", "Admin"};
        type = new JComboBox<>(typeOptions);
        type.setFont(textFont);
        type.setMaximumSize(new Dimension(300, 40));
        type.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));

        idLabel = new JLabel("ID");
        idLabel.setFont(labelFont);
        idLabel.setForeground(new Color(0, 102, 102));
        idT = new JTextField("Entrez votre ID");
        idT.setFont(textFont);
        idT.setMaximumSize(new Dimension(300, 40));
        idT.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        idT.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (idT.getText().equals("Entrez votre ID")) {
                    idT.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (idT.getText().isEmpty()) {
                    idT.setText("Entrez votre ID");
                }
            }
        });

        passwordL = new JLabel("Mot de Passe");
        passwordL.setFont(labelFont);
        passwordL.setForeground(new Color(0, 102, 102));
        passwordF = new JPasswordField();
        passwordF.setFont(textFont);
        passwordF.setMaximumSize(new Dimension(300, 40));
        passwordF.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));

        leftPanel.add(nLabel);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(nT);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(npLabel);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(npT);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(typeLabel);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(type);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(idLabel);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(idT);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(passwordL);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(passwordF);
        leftPanel.add(Box.createVerticalStrut(20));

        // Boutons
        signB = new JButton("S'inscrire");
        signB.setFont(new Font("Segoe UI", Font.BOLD, 16));
        signB.setForeground(Color.WHITE);
        signB.setFocusPainted(false);
        signB.setAlignmentX(Component.CENTER_ALIGNMENT);
        signB.setMaximumSize(new Dimension(300, 45));
        signB.setBorder(BorderFactory.createEmptyBorder());
        signB.setOpaque(true);
        signB.setBackground(new Color(0, 102, 102)); // Fallback color
        signB.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(147, 112, 219), getWidth(), 0, new Color(70, 130, 180));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 20, 20);
                super.paint(g, c);
            }
        });

        signB.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent evt) {
                signB.setBackground(new Color(0, 120, 120));
            }

            @Override
            public void mouseExited(MouseEvent evt) {
                signB.setBackground(new Color(0, 102, 102));
            }
        });

        retourB = new JButton("Retour");
        retourB.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        retourB.setForeground(new Color(0, 102, 102));
        retourB.setBackground(Color.WHITE);
        retourB.setFocusPainted(false);
        retourB.setAlignmentX(Component.CENTER_ALIGNMENT);
        retourB.setMaximumSize(new Dimension(300, 40));
        retourB.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 102), 1, true));

        leftPanel.add(signB);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(retourB);
        leftPanel.add(Box.createVerticalStrut(20));

        // Lien de connexion
        loginL = new JLabel("Vous avez déjà un compte ? Connectez-vous");
        loginL.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loginL.setForeground(new Color(0, 0, 255));
        loginL.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginL.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        loginL.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent evt) {
                loginL.setForeground(new Color(0, 102, 255));
                loginL.setText("<html><u>Vous avez déjà un compte ? Connectez-vous</u></html>");
            }

            @Override
            public void mouseExited(MouseEvent evt) {
                loginL.setForeground(new Color(0, 0, 255));
                loginL.setText("Vous avez déjà un compte ? Connectez-vous");
            }

            @Override
            public void mouseClicked(MouseEvent evt) {
                dispose();
                new Login().setVisible(true);
            }
        });

        leftPanel.add(loginL);

        add(leftPanel, BorderLayout.WEST);

        // Divider Panel (Vertical Line)
        dividerPanel = new JPanel();
        dividerPanel.setBackground(new Color(0, 102, 102));
        dividerPanel.setPreferredSize(new Dimension(2, 600));
        add(dividerPanel, BorderLayout.CENTER);

        // Right Panel with Gradient Background and User Image
        rightPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(255, 255, 255), 0, getHeight(), new Color(255, 255, 255));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        rightPanel.setPreferredSize(new Dimension(500, 600));
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));

        // User Image
        JLabel userImageLabel = new JLabel(new ImageIcon("C:\\Users\\NET GO\\Downloads\\OIP (1).jpeg"));
        userImageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        userImageLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        rightPanel.add(userImageLabel);

        // Bienvenue Label
        JLabel welcomeLabel = new JLabel("Bienvenue chez Pharmacie ISIMG");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        welcomeLabel.setForeground(new Color(0, 102, 102));
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        rightPanel.add(welcomeLabel);
        rightPanel.add(Box.createVerticalStrut(10));

        // Welcome Message
        JLabel welcomeMessageLabel = new JLabel("<html>Nous te souhaitons la bienvenue au sein de notre équipe et sommes convaincus que tu seras un atout précieux pour la pharmacie. Chaque début comporte son lot de défis, mais nous croyons en tes compétences et en ta volonté d’apprendre et de progresser. N’hésite pas à poser des questions " +
                "et à demander de l’aide – nous sommes tous là pour nous soutenir " +
                "mutuellement. Ton rôle ne se limite pas à la délivrance des médicaments : " +
                "tu participes activement au bien-être et à la santé de chaque patient " +
                "que nous accueillons. Avance avec confiance, car ton parcours professionnel " +
                "commence aujourd’hui, et nous sommes fiers de t’avoir parmi nous.</html>");
        welcomeMessageLabel.setFont(new Font("Noto Serif", Font.PLAIN, 14));
        welcomeMessageLabel.setForeground(new Color(0, 102, 102));
        welcomeMessageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        rightPanel.add(welcomeMessageLabel);

        rightPanel.add(Box.createVerticalGlue());

        add(rightPanel, BorderLayout.EAST);

        // Actions
        signB.addActionListener(e -> {
            try {
                String nom = nT.getText().trim();
                String prenom = npT.getText().trim();
                String type1 = type.getSelectedItem().toString();
                String id = idT.getText().trim();
                String password = new String(passwordF.getPassword()).trim();

                if (nom.equals("Entrez votre nom") || prenom.equals("Entrez votre prénom") ||
                        id.equals("Entrez votre ID") || password.isEmpty()) {
                    shakePanel(leftPanel);
                    JOptionPane.showMessageDialog(null, "Veuillez remplir tous les champs !", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String typeUpper = type1.toUpperCase();
                if (!typeUpper.equals("PHARMACIEN") && !typeUpper.equals("ADMIN")) {
                    shakePanel(leftPanel);
                    JOptionPane.showMessageDialog(null, "Le type doit être 'Pharmacien' ou 'Admin' !", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int idVal = Integer.parseInt(id);
                if (idVal <= 0) {
                    shakePanel(leftPanel);
                    JOptionPane.showMessageDialog(null, "L'ID doit être un nombre positif !", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                utilisateur user = new utilisateur(idVal, password, nom, prenom, type1);
                SignUpC s = new SignUpC(user);

                if (s.ajout()) {
                    JOptionPane.showMessageDialog(null, "Compte créé avec succès !", "Succès", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                    new Login().setVisible(true);
                } else {
                    shakePanel(leftPanel);
                    JOptionPane.showMessageDialog(null, "Ce compte existe déjà !", "Erreur", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                shakePanel(leftPanel);
                JOptionPane.showMessageDialog(null, "L'ID doit être un nombre entier !", "Erreur", JOptionPane.WARNING_MESSAGE);
            } catch (SQLException e1) {
                shakePanel(leftPanel);
                JOptionPane.showMessageDialog(null, "Erreur lors de la création du compte", "Erreur SQL", JOptionPane.ERROR_MESSAGE);
            }
        });

        retourB.addActionListener(e -> {
            dispose();
            new Login().setVisible(true);
        });

        setVisible(true);
    }

    private void shakePanel(JPanel panel) {
        Timer timer = new Timer(50, new ActionListener() {
            int count = 0;
            int offset = 10;
            boolean direction = true;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (count < 4) {
                    panel.setLocation(direction ? offset : -offset, 0);
                    direction = !direction;
                    count++;
                } else {
                    panel.setLocation(0, 0);
                    ((Timer) e.getSource()).stop();
                }
                panel.revalidate();
                panel.repaint();
            }
        });
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SignUp::new);
    }
}