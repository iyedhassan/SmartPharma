package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import Controller.loginC;

public class Login extends JFrame {

    private JPanel leftPanel;
    private GradientPanel rightPanel;
    private JTextField idField;
    private JPasswordField passwordField;
    private JComboBox<String> typeComboBox;
    private JButton loginButton, signUpButton;

    // Color constants
    private static final Color BUTTON_COLOR = new Color(0, 102, 102);
    private static final Color BUTTON_HOVER_COLOR = new Color(0, 120, 120);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color LABEL_COLOR = new Color(0, 102, 102);
    private static final Color TEXTFIELD_BACKGROUND = Color.WHITE;

    public Login() {
        setTitle("Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 500);
        setLayout(null);
        setLocationRelativeTo(null);

        // Panel splash avec le même fond dégradé
        GradientPanel splashPanel = new GradientPanel();
        splashPanel.setLayout(null);
        splashPanel.setBounds(0, 0, 800, 500);

        // Image splash centrée
        ImageIcon originalIcon = new ImageIcon("images/bg4.jpeg");
        Image scaledImage = originalIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));
        imageLabel.setBounds(300, 100, 200, 200);
        splashPanel.add(imageLabel);

        // Titre
        JLabel titleLabel = new JLabel("ISIMG Pharmacy");
        titleLabel.setFont(new Font("Showcard Gothic", Font.PLAIN, 26));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(250, 320, 300, 40);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        splashPanel.add(titleLabel);

        add(splashPanel);
        setVisible(true);

        // Timer : après 5 secondes, on charge les vrais composants
        Timer timer = new Timer(5000, e -> {
            remove(splashPanel);
            repaint();
            initializeLeftPanel();
            initializeRightPanel();
            addComponentsToFrame();
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void initializeLeftPanel() {
        leftPanel = new JPanel();
        leftPanel.setLayout(null);
        leftPanel.setBackground(BACKGROUND_COLOR);
        leftPanel.setBounds(0, 0, 400, 500);

        JLabel welcomeLabel = createLabel("Bienvenue", new Font("Segoe UI", Font.BOLD, 32), LABEL_COLOR, 120, 50, 200, 40);
        leftPanel.add(welcomeLabel);

        JLabel idLabel = createLabel("Identifiant", new Font("Segoe UI", Font.PLAIN, 14), Color.BLACK, 30, 130, 100, 20);
        leftPanel.add(idLabel);

        idField = new JTextField();
        idField.setBounds(30, 155, 343, 35);
        idField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        idField.setBackground(TEXTFIELD_BACKGROUND);
        idField.setBorder(BorderFactory.createLineBorder(LABEL_COLOR, 1));
        idField.setCaretColor(LABEL_COLOR);
        leftPanel.add(idField);

        JLabel passwordLabel = createLabel("Mot de passe", new Font("Segoe UI", Font.PLAIN, 14), Color.BLACK, 30, 205, 100, 20);
        leftPanel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(30, 230, 343, 35);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setBackground(TEXTFIELD_BACKGROUND);
        passwordField.setBorder(BorderFactory.createLineBorder(LABEL_COLOR, 1));
        passwordField.setCaretColor(LABEL_COLOR);
        leftPanel.add(passwordField);

        JLabel typeLabel = createLabel("Type d'utilisateur", new Font("Segoe UI", Font.PLAIN, 14), Color.BLACK, 30, 280, 150, 20);
        leftPanel.add(typeLabel);

        typeComboBox = new JComboBox<>(new String[]{"ADMIN", "PHARMACIEN"});
        typeComboBox.setBounds(30, 305, 343, 35);
        typeComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        typeComboBox.setBackground(TEXTFIELD_BACKGROUND);
        typeComboBox.setBorder(BorderFactory.createLineBorder(LABEL_COLOR, 1));
        leftPanel.add(typeComboBox);

        loginButton = createStyledButton("Connexion");
        loginButton.setBounds(30, 360, 343, 40);
        loginButton.addActionListener(e -> handleLogin());
        leftPanel.add(loginButton);

        JLabel signUpLabel = createLabel("Pas de compte ?", new Font("Segoe UI", Font.PLAIN, 13), Color.BLACK, 30, 420, 150, 20);
        leftPanel.add(signUpLabel);

        signUpButton = createStyledButton("Créer un compte");
        signUpButton.setBounds(180, 415, 160, 30);

        signUpButton.addActionListener(e -> {
            new SignUp();
            dispose();
        });
        leftPanel.add(signUpButton);
    }

    private void initializeRightPanel() {
        rightPanel = new GradientPanel();
        rightPanel.setLayout(null);
        rightPanel.setBounds(400, 0, 400, 500);

        JLabel imageLabel = new JLabel(new ImageIcon("images/bg4.jpeg"));
        imageLabel.setBounds(100, 130, 200, 200);
        rightPanel.add(imageLabel);

        JLabel pharmacyName = createLabel("ISIMG Pharmacie", new Font("Showcard Gothic", Font.PLAIN, 22), Color.WHITE, 120, 350, 250, 30);
        rightPanel.add(pharmacyName);


    }

    private void addComponentsToFrame() {
        add(leftPanel);
        add(rightPanel);
        setIconImage(new ImageIcon("images/pict.png").getImage());
        revalidate();
        repaint();
    }

    private JLabel createLabel(String text, Font font, Color color, int x, int y, int width, int height) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        label.setBounds(x, y, width, height);
        return label;
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(BUTTON_COLOR);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(BUTTON_HOVER_COLOR);
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(BUTTON_COLOR);
            }

            public void mousePressed(MouseEvent e) {
                button.setBackground(BUTTON_HOVER_COLOR.darker());
            }

            public void mouseReleased(MouseEvent e) {
                button.setBackground(BUTTON_COLOR);
            }
        });

        return button;
    }

    private void handleLogin() {
        try {
            String login = idField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            String selectedType = (String) typeComboBox.getSelectedItem();

            if (login.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "L'identifiant et le mot de passe sont requis.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int id = Integer.parseInt(login);
            loginC loginController = new loginC(id, password, selectedType);
            String userType = loginController.getType();

            if ("error1".equals(userType)) {
                JOptionPane.showMessageDialog(this, "Aucun compte trouvé avec cet identifiant.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if ("error2".equals(userType)) {
                JOptionPane.showMessageDialog(this, "Mot de passe incorrect.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!selectedType.equalsIgnoreCase(userType)) {
                JOptionPane.showMessageDialog(this, "Le type sélectionné ne correspond pas à votre rôle réel.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (selectedType.equals("PHARMACIEN")) {
                showAboutWindowPharmacien();
            }

            if (selectedType.equals("ADMIN")) {
                showAboutWindow();
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "L'identifiant doit être un nombre entier.", "Erreur", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur de connexion à la base de données.", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Méthode pour afficher la fenêtre "À propos" de l'administrateur
    private void showAboutWindow() {
        JFrame aboutWindow = new JFrame("À propos de la Partie Administrateur");
        aboutWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        JTextArea textArea = new JTextArea();
        textArea.setText("Partie Administrateur :\n\n"
                + " Gérer les clients : Cette fonction permet à l'administrateur de gérer les informations des clients, "
                + "d'ajouter, modifier ou supprimer des clients dans le système.\n\n"
                + " Gérer les médicaments : L'administrateur peut gérer le catalogue des médicaments disponibles, "
                + "ajouter de nouveaux médicaments ou mettre à jour les informations existantes.\n\n"
                + " Gérer le stock d'un médicament : Cette fonction permet de suivre le stock de chaque médicament "
                + "et d'ajuster les quantités en fonction des ventes ou des réapprovisionnements.\n\n"
                + "Ces fonctionnalités permettent à l'administrateur de maintenir une gestion efficace et fluide de la pharmacie.");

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

        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                aboutWindow.dispose();
                adminGUI adminGUIFrame = new adminGUI();
                adminGUIFrame.setVisible(true);
                dispose();
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(okButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        aboutWindow.setContentPane(panel);
        aboutWindow.pack();
        aboutWindow.setLocationRelativeTo(this);
        aboutWindow.setVisible(true);
        aboutWindow.setSize(650, 550);
    }

    // Méthode pour afficher la fenêtre "À propos" du pharmacien
    private void showAboutWindowPharmacien() {
        JFrame aboutWindow = new JFrame("À propos de la Partie Pharmacien");
        aboutWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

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

        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                aboutWindow.dispose();
                pharmacienGUI pharmacienGUIFrame = new pharmacienGUI();
                pharmacienGUIFrame.setVisible(true);
                dispose();
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(okButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        aboutWindow.setContentPane(panel);
        aboutWindow.pack();
        aboutWindow.setLocationRelativeTo(this);
        aboutWindow.setVisible(true);
        aboutWindow.setSize(650, 550);
    }

    class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            RenderingHints rh = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHints(rh);
            GradientPaint gp = new GradientPaint(0, 0, new Color(0, 102, 102), 0, getHeight(), new Color(0, 153, 153));
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}