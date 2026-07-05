package view;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.DefaultTableCellRenderer;
import java.io.*;

import Controller.OrdC;
import Controller.ordC1;
import model.beans.ligne_ord;
import model.beans.ordonnance;
import model.entity.ordonanceDAO;

public class gestionOrd extends JFrame {
    private JPanel leftPanel;
    private JPanel rightPanel;
    private JPanel titlePanel;
    private JPanel contentPanel;
    private RoundedButton bAjouter;
    private RoundedButton bEnregistrer;
    private RoundedButton bSupprimer;
    private RoundedButton bFermer;
    private RoundedButton bModifier;
    private RoundedButton bDeconnecter;
    private RoundedButton bPharmacien;
    private RoundedButton bAbout;
    private RoundedButton bImprimer;
    private JTextField tido;
    private JTextField tidm;
    private JTextField tqt;
    private JTextField tidc;
    private JLabel titleLabel;
    private JLabel ido;
    private JLabel idm;
    private JLabel qt;
    private JLabel idc;
    private DefaultTableModel modelTable;
    private JTable tableOrd;
    private List<OrdC> allOrd;
    private int lastRow = -1;

    public gestionOrd() {
        setTitle("Gestion d'Ordonnance");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);

        // Content Pane with Background
        BackgroundPanel backgroundPanel = new BackgroundPanel("images/bg2.jpg");
        backgroundPanel.setLayout(new BorderLayout());
        setContentPane(backgroundPanel);

        // ===================== PANNEAU GAUCHE =====================
        leftPanel = new JPanel();
        leftPanel.setOpaque(false);
        leftPanel.setLayout(new BorderLayout());
        leftPanel.setPreferredSize(new Dimension(400, 600));

        // Title Panel
        titlePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 102, 102), 0, getHeight(), new Color(0, 153, 153));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        titlePanel.setPreferredSize(new Dimension(400, 60));
        titlePanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 10));

        titleLabel = new JLabel("Gestion d'Ordonnance");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        titlePanel.add(titleLabel);
        leftPanel.add(titlePanel, BorderLayout.NORTH);

        // Content Panel for Inputs and Buttons
        contentPanel = new JPanel();
        contentPanel.setOpaque(false);
        contentPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 5, 10, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Champs
        Font labelFont = new Font("Segoe UI", Font.BOLD, 16);

        ido = new JLabel("ID d'Ordonnance");
        ido.setFont(labelFont);
        ido.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        contentPanel.add(ido, gbc);
        tido = new RoundedTextField("Entrez l'ID de l'ordonnance");
        tido.setPreferredSize(new Dimension(300, 30));
        gbc.gridx = 1;
        contentPanel.add(tido, gbc);

        idc = new JLabel("ID de Client");
        idc.setFont(labelFont);
        idc.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 1;
        contentPanel.add(idc, gbc);
        tidc = new RoundedTextField("Entrez l'ID du client");
        tidc.setPreferredSize(new Dimension(300, 30));
        gbc.gridx = 1;
        contentPanel.add(tidc, gbc);

        idm = new JLabel("ID de Médicament");
        idm.setFont(labelFont);
        idm.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 2;
        contentPanel.add(idm, gbc);
        tidm = new RoundedTextField("Entrez l'ID du médicament");
        tidm.setPreferredSize(new Dimension(300, 30));
        gbc.gridx = 1;
        contentPanel.add(tidm, gbc);

        qt = new JLabel("Quantité");
        qt.setFont(labelFont);
        qt.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 3;
        contentPanel.add(qt, gbc);
        tqt = new RoundedTextField("Entrez la quantité");
        tqt.setPreferredSize(new Dimension(300, 30));
        gbc.gridx = 1;
        contentPanel.add(tqt, gbc);

        // Boutons
        bAjouter = new RoundedButton("Ajouter");
        bModifier = new RoundedButton("Modifier");
        bSupprimer = new RoundedButton("Supprimer");
        bEnregistrer = new RoundedButton("Enregistrer");
        bFermer = new RoundedButton("Fermer");
        bDeconnecter = new RoundedButton("Déconnexion");
        bPharmacien = new RoundedButton("Pharmacien");
        bAbout = new RoundedButton("À propos");
        bImprimer = new RoundedButton("Imprimer");

        RoundedButton[] buttons = { bAjouter, bModifier, bSupprimer, bEnregistrer, bFermer, bPharmacien, bDeconnecter, bAbout };

        int row = 4;
        int column = 0;
        for (RoundedButton btn : buttons) {
            customizeButton(btn);
            gbc.gridx = column;
            gbc.gridy = row;
            contentPanel.add(btn, gbc);
            column++;
            if (column == 2) {
                column = 0;
                row++;
            }
        }

        leftPanel.add(contentPanel, BorderLayout.CENTER);
        backgroundPanel.add(leftPanel, BorderLayout.WEST);

        // ===================== PANNEAU DROIT =====================
        rightPanel = new JPanel();
        rightPanel.setOpaque(false);
        rightPanel.setLayout(new BorderLayout());
        rightPanel.setPreferredSize(new Dimension(600, 600));

        // Table
        modelTable = new DefaultTableModel(new Object[][]{}, new String[]{"Id Ordonnance", "Id Client", "Id Médicament", "Quantité"});
        load();
        tableOrd = new JTable(modelTable) {
            @Override
            public Component prepareRenderer(javax.swing.table.TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245));
                } else {
                    c.setBackground(new Color(0, 102, 102));
                    c.setForeground(Color.WHITE);
                }
                return c;
            }
        };
        tableOrd.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tableOrd.setRowHeight(25);
        tableOrd.setGridColor(new Color(211, 211, 211));
        tableOrd.setShowGrid(true);
        tableOrd.setOpaque(true);
        tableOrd.setBackground(Color.WHITE);
        tableOrd.setForeground(Color.BLACK);

        // Center all columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tableOrd.getColumnCount(); i++) {
            tableOrd.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        // Custom Header
        JTableHeader header = tableOrd.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 16));
        header.setForeground(Color.WHITE);
        header.setBackground(new Color(0, 102, 102));
        header.setOpaque(false);
        header.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 102)));
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setBackground(new Color(0, 102, 102));
                c.setForeground(Color.WHITE);
                ((JLabel) c).setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
                ((JLabel) c).setHorizontalAlignment(SwingConstants.CENTER);
                return c;
            }
        });

        // Hover Effect
        tableOrd.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int row = tableOrd.rowAtPoint(e.getPoint());
                if (row != lastRow) {
                    if (lastRow != -1 && !tableOrd.isRowSelected(lastRow)) {
                        tableOrd.repaint(tableOrd.getCellRect(lastRow, 0, true));
                    }
                    lastRow = row;
                    if (row != -1 && !tableOrd.isRowSelected(row)) {
                        tableOrd.repaint(tableOrd.getCellRect(row, 0, true));
                    }
                }
            }
        });
        tableOrd.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                if (lastRow != -1 && !tableOrd.isRowSelected(lastRow)) {
                    tableOrd.repaint(tableOrd.getCellRect(lastRow, 0, true));
                    lastRow = -1;
                }
            }
        });
        tableOrd.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected && row == tableOrd.rowAtPoint(tableOrd.getMousePosition())) {
                    c.setBackground(new Color(230, 240, 240));
                }
                return c;
            }
        });

        // Scroll Pane
        JScrollPane scrollPane = new JScrollPane(tableOrd);
        scrollPane.setOpaque(true);
        scrollPane.setBackground(new Color(249, 249, 249, 230));
        scrollPane.getViewport().setOpaque(true);
        scrollPane.getViewport().setBackground(new Color(249, 249, 249, 230));
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(211, 211, 211), 1, true));

        // Imprimer Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 10));
        buttonPanel.setOpaque(true);
        buttonPanel.setBackground(new Color(249, 249, 249, 230));
        customizeButton(bImprimer);
        bImprimer.setPreferredSize(new Dimension(100, 30));
        buttonPanel.add(bImprimer);

        // Printer Image
        JLabel printerIcon = new JLabel();
        try {
            ImageIcon icon = new ImageIcon("images/OIP (3).jpg");
            Image scaledImage = icon.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
            printerIcon.setIcon(new ImageIcon(scaledImage));
        } catch (Exception e) {
            printerIcon.setText("Printer");
            printerIcon.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            System.out.println("Erreur chargement OIP (3).jpg: " + e.getMessage());
        }
        printerIcon.setOpaque(true);
        printerIcon.setBackground(Color.WHITE);
        printerIcon.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        buttonPanel.add(printerIcon);

        rightPanel.add(scrollPane, BorderLayout.CENTER);
        rightPanel.add(buttonPanel, BorderLayout.SOUTH);
        backgroundPanel.add(rightPanel, BorderLayout.CENTER);

        setIconImage(new ImageIcon("images/pict.png").getImage());
        setVisible(true);

        // ===================== ACTIONS =====================
        bAjouter.addActionListener(e -> {
            try {
                String tido1 = tido.getText().trim();
                String tidc1 = tidc.getText().trim();
                String tidm1 = tidm.getText().trim();
                String qt1 = tqt.getText().trim();

                if (tido1.isEmpty() || tidc1.isEmpty() || tidm1.isEmpty() || qt1.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Tous les champs sont obligatoires !", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int idoVal = Integer.parseInt(tido1);
                int idcVal = Integer.parseInt(tidc1);
                int idmVal = Integer.parseInt(tidm1);
                int qtVal = Integer.parseInt(qt1);

                if (idoVal <= 0 || idcVal <= 0 || idmVal <= 0 || qtVal <= 0) {
                    JOptionPane.showMessageDialog(null, "Les IDs et la quantité doivent être positifs !", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                ordC1 c = new ordC1();
                c.insert(new ordonnance(idoVal, idcVal), new ligne_ord(idmVal, idoVal, qtVal));
                JOptionPane.showMessageDialog(null, "Ordonnance ajoutée avec succès", "Succès", JOptionPane.INFORMATION_MESSAGE);
                load();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Les IDs et la quantité doivent être des nombres entiers !", "Erreur", JOptionPane.WARNING_MESSAGE);
            } catch (SQLException e1) {
                JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout de l'ordonnance", "Erreur SQL", JOptionPane.ERROR_MESSAGE);
            }
        });

        bModifier.addActionListener(e -> {
            try {
                String tido1 = tido.getText().trim();
                String tidc1 = tidc.getText().trim();
                String tidm1 = tidm.getText().trim();
                String qt1 = tqt.getText().trim();

                if (tido1.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "L'ID de l'ordonnance est obligatoire !", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int idoVal = Integer.parseInt(tido1);
                if (idoVal <= 0) throw new NumberFormatException();

                Integer idcVal = null;
                Integer idmVal = null;
                Integer qtVal = null;

                if (!tidc1.isEmpty()) {
                    int val = Integer.parseInt(tidc1);
                    if (val <= 0) throw new NumberFormatException();
                    idcVal = val;
                }

                if (!tidm1.isEmpty()) {
                    int val = Integer.parseInt(tidm1);
                    if (val <= 0) throw new NumberFormatException();
                    idmVal = val;
                }

                if (!qt1.isEmpty()) {
                    int val = Integer.parseInt(qt1);
                    if (val <= 0) throw new NumberFormatException();
                    qtVal = val;
                }

                if (idcVal == null && idmVal == null && qtVal == null) {
                    JOptionPane.showMessageDialog(null, "Aucune donnée à modifier !", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                ordonnance o = new ordonnance();
                o.setId_ordonnance(idoVal);
                if (idcVal != null) o.setIdclient(idcVal);

                ligne_ord l = new ligne_ord();
                l.setId_ordonnance(idoVal);
                if (idmVal != null) l.setId_medicament(idmVal);
                if (qtVal != null) l.setQuantité(qtVal);

                ordC1 c = new ordC1();
                c.modifier(o, l);

                JOptionPane.showMessageDialog(null, "Ordonnance modifiée avec succès", "Succès", JOptionPane.INFORMATION_MESSAGE);
                load();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Les IDs et la quantité doivent être des entiers positifs !", "Erreur", JOptionPane.WARNING_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Erreur lors de la mise à jour : " + ex.getMessage(), "Erreur SQL", JOptionPane.ERROR_MESSAGE);
            }
        });


        bSupprimer.addActionListener(e -> {
            try {
                String tido1 = tido.getText().trim();
                if (tido1.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "L'ID de l'ordonnance est obligatoire !", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int idoVal = Integer.parseInt(tido1);
                if (idoVal <= 0) {
                    JOptionPane.showMessageDialog(null, "L'ID de l'ordonnance doit être positif !", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int choix = JOptionPane.showConfirmDialog(null, "Voulez-vous vraiment supprimer cette ordonnance ?", "Confirmation de suppression", JOptionPane.YES_NO_OPTION);
                if (choix == JOptionPane.YES_OPTION) {
                    ordC1 c = new ordC1();
                    c.supprimer(idoVal);
                    JOptionPane.showMessageDialog(null, "Ordonnance supprimée avec succès", "Succès", JOptionPane.INFORMATION_MESSAGE);
                    load();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "L'ID de l'ordonnance doit être un nombre entier !", "Erreur", JOptionPane.WARNING_MESSAGE);
            } catch (SQLException e1) {
                JOptionPane.showMessageDialog(null, "Erreur lors de la suppression de l'ordonnance", "Erreur SQL", JOptionPane.ERROR_MESSAGE);
            }
        });

        bEnregistrer.addActionListener(e -> load());

        bFermer.addActionListener(e -> {
            int choix = JOptionPane.showConfirmDialog(null, "Êtes-vous sûr de fermer l'application ?", "Confirmation de fermer", JOptionPane.YES_NO_OPTION);
            if (choix == JOptionPane.YES_OPTION) {
                dispose();
            }
        });

        bDeconnecter.addActionListener(e -> {
            dispose();
            new Login().setVisible(true);
        });

        bPharmacien.addActionListener(e -> {
            dispose();
            new pharmacienGUI().setVisible(true);
        });

        bAbout.addActionListener(e -> new AboutWindow().setVisible(true));

        // Imprimer Action
        bImprimer.addActionListener(e -> {
            try {
                String fileName = JOptionPane.showInputDialog(null, "Entrez le nom du fichier (avec .txt) :", "Exporter les données", JOptionPane.PLAIN_MESSAGE);
                if (fileName == null || fileName.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Nom de fichier invalide.", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (!fileName.toLowerCase().endsWith(".txt")) {
                    fileName += ".txt";
                }

                File file = new File("liste de clients/"+fileName);
                if (file.exists()) {
                    JOptionPane.showMessageDialog(null, "Erreur : Le fichier existe déjà !", "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try (FileWriter writer = new FileWriter(file)) {
                    writer.write("Id Ordonnance\tId Client\tId Médicament\tQuantité\n");
                    for (int i = 0; i < modelTable.getRowCount(); i++) {
                        for (int j = 0; j < modelTable.getColumnCount(); j++) {
                            Object value = modelTable.getValueAt(i, j);
                            writer.write((value != null ? value.toString() : "") + "\t");
                        }
                        writer.write("\n");
                    }
                    JOptionPane.showMessageDialog(null, "Fichier créé avec succès !", "Succès", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Erreur lors de l'écriture du fichier : " + ex.getMessage(), "Erreur IO", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public void load() {
        try {
            modelTable.setRowCount(0);
            ordonanceDAO c = new ordonanceDAO();
            allOrd = c.listerOrdonnances();
            for (OrdC ord : allOrd) {
                modelTable.addRow(new Object[]{ord.getId_ordonnance(), ord.getIdclient(), ord.getId_medicament(), ord.getQuantité()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void customizeButton(RoundedButton button) {
        button.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        button.setBackground(new Color(0, 102, 102));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(300, 40));
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(new Color(0, 120, 120));
            }
            public void mouseExited(MouseEvent evt) {
                button.setBackground(new Color(0, 102, 102));
            }
        });
    }

    private class AboutWindow extends JFrame {
        public AboutWindow() {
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

            JButton okButton = new RoundedButton("OK");
            okButton.setFont(new Font("Segoe UI", Font.PLAIN, 16));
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

    class BackgroundPanel extends JPanel {
        private Image backgroundImage;

        public BackgroundPanel(String imagePath) {
            try {
                backgroundImage = new ImageIcon(imagePath).getImage();
            } catch (Exception e) {
                backgroundImage = null;
                System.out.println("Erreur chargement " + imagePath + ": " + e.getMessage());
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            } else {
                g.setColor(Color.RED);
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        }
    }

    class RoundedButton extends JButton {
        private int radius = 15;

        public RoundedButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (getModel().isArmed()) {
                g2d.setColor(getBackground().darker());
            } else {
                g2d.setColor(getBackground());
            }
            g2d.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            super.paintComponent(g);
        }

        @Override
        protected void paintBorder(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(getBackground());
            g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        }
    }

    class RoundedTextField extends JTextField {
        private int radius = 15;
        private String placeholder;

        public RoundedTextField(String placeholder) {
            super();
            this.placeholder = placeholder;
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    repaint();
                }

                @Override
                public void focusLost(FocusEvent e) {
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(Color.WHITE);
            g2d.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            super.paintComponent(g);

            if (getText().isEmpty() && !isFocusOwner() && placeholder != null) {
                g2d.setColor(new Color(100, 100, 100));
                g2d.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                FontMetrics fm = g2d.getFontMetrics();
                int x = 10;
                int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                g2d.drawString(placeholder, x, y);
            }
        }

        @Override
        protected void paintBorder(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(new Color(150, 150, 150));
            g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(gestionOrd::new);
    }
}