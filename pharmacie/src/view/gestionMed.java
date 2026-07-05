package view;

import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.DefaultTableCellRenderer;
import java.io.*;

import Controller.medicamentC;
import model.beans.medicament;

public class gestionMed extends JFrame {
    private JPanel lP;
    private JPanel rP;
    private JPanel titlePanel;
    private JPanel contentPanel;
    private RoundedButton bAjouter;
    private RoundedButton bEnregistrer;
    private RoundedButton bSupprimer;
    private RoundedButton bFermer;
    private RoundedButton bModifier;
    private RoundedButton bDeconnecter;
    private RoundedButton bAdmin;
    private RoundedButton bAbout;
    private RoundedButton bImprimer;
    private JTextField tidm;
    private JTextField tnom;
    private JTextField tstock;
    private JTextField tprix;
    private JLabel idm, nom, stock, prix, titre;
    private JTable tableM;
    private DefaultTableModel modelTable;
    private List<medicament> allM;
    private int lastRow = -1;

    public gestionMed() {
        this.setTitle("Gestion de médicament");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setPreferredSize(new Dimension(800, 540));
        this.setLayout(null);

        // Content Pane with Background
        BackgroundPanel backgroundPanel = new BackgroundPanel("images/bg2.jpg");
        backgroundPanel.setLayout(null);
        this.setContentPane(backgroundPanel);

        // Panel Gauche
        lP = new JPanel();
        lP.setOpaque(false);
        lP.setLayout(new BorderLayout());
        lP.setBounds(0, 0, 400, 500);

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

        titre = new JLabel("Gestion de médicament");
        titre.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titre.setForeground(Color.WHITE);
        titre.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        titlePanel.add(titre);
        lP.add(titlePanel, BorderLayout.NORTH);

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
        idm = new JLabel("ID de médicament");
        idm.setFont(labelFont);
        idm.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        contentPanel.add(idm, gbc);
        tidm = new RoundedTextField("Entrez l'ID du médicament");
        tidm.setPreferredSize(new Dimension(100, 25));
        gbc.gridx = 1;
        contentPanel.add(tidm, gbc);

        nom = new JLabel("Nom");
        nom.setFont(labelFont);
        nom.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 1;
        contentPanel.add(nom, gbc);
        tnom = new RoundedTextField("Entrez le nom du médicament");
        tnom.setPreferredSize(new Dimension(100, 25));
        gbc.gridx = 1;
        contentPanel.add(tnom, gbc);

        stock = new JLabel("Stock");
        stock.setFont(labelFont);
        stock.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 2;
        contentPanel.add(stock, gbc);
        tstock = new RoundedTextField("Entrez le stock");
        tstock.setPreferredSize(new Dimension(100, 25));
        gbc.gridx = 1;
        contentPanel.add(tstock, gbc);

        prix = new JLabel("Prix");
        prix.setFont(labelFont);
        prix.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 3;
        contentPanel.add(prix, gbc);
        tprix = new RoundedTextField("Entrez le prix");
        tprix.setPreferredSize(new Dimension(100, 25));
        gbc.gridx = 1;
        contentPanel.add(tprix, gbc);

        // Boutons
        bAjouter = new RoundedButton("Ajouter");
        bModifier = new RoundedButton("Modifier");
        bSupprimer = new RoundedButton("Supprimer");
        bEnregistrer = new RoundedButton("Enregistrer");
        bFermer = new RoundedButton("Fermer");
        bDeconnecter = new RoundedButton("Déconnecter");
        bAdmin = new RoundedButton("Admin");
        bAbout = new RoundedButton("À propos");

        RoundedButton[] boutons = { bAjouter, bModifier, bSupprimer, bEnregistrer, bFermer, bAdmin, bDeconnecter, bAbout };

        int row = 4;
        int column = 0;
        for (RoundedButton btn : boutons) {
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            btn.setForeground(Color.WHITE);
            btn.setBackground(new Color(0, 102, 102));
            gbc.gridx = column;
            gbc.gridy = row;
            contentPanel.add(btn, gbc);
            column++;
            if (column == 2) {
                column = 0;
                row++;
            }
        }

        lP.add(contentPanel, BorderLayout.CENTER);

        // Table
        modelTable = new DefaultTableModel(new Object[][]{}, new String[]{"Id médicament", "Nom", "Stock", "Prix"});
        load();
        tableM = new JTable(modelTable) {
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
        tableM.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tableM.setRowHeight(25);
        tableM.setGridColor(new Color(211, 211, 211));
        tableM.setShowGrid(true);
        tableM.setOpaque(true);
        tableM.setBackground(Color.WHITE);
        tableM.setForeground(Color.BLACK);

        // Custom Cell Renderer for Alignment
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tableM.getColumnModel().getColumn(0).setCellRenderer(centerRenderer); // Id médicament
        tableM.getColumnModel().getColumn(2).setCellRenderer(centerRenderer); // Stock
        tableM.getColumnModel().getColumn(3).setCellRenderer(centerRenderer); // Prix

        DefaultTableCellRenderer leftRenderer = new DefaultTableCellRenderer();
        leftRenderer.setHorizontalAlignment(SwingConstants.LEFT);
        tableM.getColumnModel().getColumn(1).setCellRenderer(leftRenderer); // Nom

        // Custom Header
        JTableHeader header = tableM.getTableHeader();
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
        tableM.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int row = tableM.rowAtPoint(e.getPoint());
                if (row != lastRow) {
                    if (lastRow != -1 && !tableM.isRowSelected(lastRow)) {
                        tableM.repaint(tableM.getCellRect(lastRow, 0, true));
                    }
                    lastRow = row;
                    if (row != -1 && !tableM.isRowSelected(row)) {
                        tableM.repaint(tableM.getCellRect(row, 0, true));
                    }
                }
            }
        });
        tableM.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                if (lastRow != -1 && !tableM.isRowSelected(lastRow)) {
                    tableM.repaint(tableM.getCellRect(lastRow, 0, true));
                    lastRow = -1;
                }
            }
        });
        tableM.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected && row == tableM.rowAtPoint(tableM.getMousePosition())) {
                    c.setBackground(new Color(230, 240, 240));
                }
                return c;
            }
        });

        // Scroll Pane
        JScrollPane scrollPane = new JScrollPane(tableM);
        scrollPane.setOpaque(true);
        scrollPane.setBackground(new Color(249, 249, 249, 230));
        scrollPane.getViewport().setOpaque(true);
        scrollPane.getViewport().setBackground(new Color(249, 249, 249, 230));
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(211, 211, 211), 1, true));

        // Imprimer Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 10));
        buttonPanel.setOpaque(true);
        buttonPanel.setBackground(new Color(249, 249, 249, 230));
        bImprimer = new RoundedButton("Imprimer");
        bImprimer.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        bImprimer.setForeground(Color.WHITE);
        bImprimer.setBackground(new Color(0, 102, 102));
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

        // Panel Droit
        rP = new JPanel();
        rP.setOpaque(false);
        rP.setLayout(new BorderLayout());
        rP.add(scrollPane, BorderLayout.CENTER);
        rP.add(buttonPanel, BorderLayout.SOUTH);
        rP.setBounds(400, 0, 400, 500);

        backgroundPanel.add(lP);
        backgroundPanel.add(rP);
        this.setIconImage(new ImageIcon("images/pict.png").getImage());
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);

        // Actions
        bAjouter.addActionListener(e -> {
            try {
                String tidm1 = tidm.getText().trim();
                String tnom1 = tnom.getText().trim();
                String tstock1 = tstock.getText().trim();
                String tprix1 = tprix.getText().trim();

                if (tidm1.isEmpty() || tnom1.isEmpty() || tstock1.isEmpty() || tprix1.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Tous les champs sont obligatoires.", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(tidm1);
                if (id <= 0) throw new NumberFormatException();

                if (!tnom1.matches("[a-zA-ZéèàçêîïâôùÉÈÀÇÊÎÏÂÔÙ\\s-]+")) {
                    JOptionPane.showMessageDialog(null, "Le nom du médicament doit contenir uniquement des lettres", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int stock = Integer.parseInt(tstock1);
                if (stock < 0) throw new NumberFormatException();

                double prix = Double.parseDouble(tprix1);
                if (prix < 0) throw new NumberFormatException();

                medicamentC c = new medicamentC();
                c.ajout(new medicament(id, tnom1, stock, prix));
                JOptionPane.showMessageDialog(null, "Médicament ajouté avec succès", "Succès", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "ID, stock ou prix invalide (doit être positif)", "Erreur", JOptionPane.WARNING_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout en base de données", "Erreur SQL", JOptionPane.ERROR_MESSAGE);
            }
        });

        bModifier.addActionListener(e -> {
            try {
                String tidm1 = tidm.getText().trim();
                if (tidm1.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "L'ID est requis.", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(tidm1);
                if (id <= 0) throw new NumberFormatException();

                String nom = tnom.getText().trim();
                String stockStr = tstock.getText().trim();
                String prixStr = tprix.getText().trim();

                String nomV = null;
                int stockV = -1;
                double prixV = -1;

                if (!nom.isEmpty()) {
                    if (!nom.matches("[a-zA-ZéèàçêîïâôùÉÈÀÇÊÎÏÂÔÙ\\s-]+")) {
                        JOptionPane.showMessageDialog(null, "Nom invalide", "Erreur", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    nomV = nom;
                }

                if (!stockStr.isEmpty()) {
                    int s = Integer.parseInt(stockStr);
                    if (s < 0) throw new NumberFormatException();
                    stockV = s;
                }

                if (!prixStr.isEmpty()) {
                    double p = Double.parseDouble(prixStr);
                    if (p < 0) throw new NumberFormatException();
                    prixV = p;
                }

                if (nomV == null && stockV == -1 && prixV == -1) {
                    JOptionPane.showMessageDialog(null, "Aucune donnée à modifier.", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                medicament mc = new medicament(id, nomV, stockV, prixV);
                medicamentC m = new medicamentC();
                m.modifier(mc);
                JOptionPane.showMessageDialog(null, "Médicament modifié avec succès", "Succès", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "ID, stock ou prix invalide (doit être positif)", "Erreur", JOptionPane.WARNING_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Erreur lors de la mise à jour", "Erreur SQL", JOptionPane.ERROR_MESSAGE);
            }
        });

        bSupprimer.addActionListener(e -> {
            try {
                String tidm1 = tidm.getText().trim();
                if (tidm1.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "L'ID du médicament doit être renseigné.", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(tidm1);
                if (id <= 0) throw new NumberFormatException();

                int choix = JOptionPane.showConfirmDialog(null, "Voulez-vous vraiment supprimer ce médicament ?", "Confirmation de suppression", JOptionPane.YES_NO_OPTION);
                if (choix == JOptionPane.YES_OPTION) {
                    medicamentC c = new medicamentC();
                    c.supprimer(id);
                    JOptionPane.showMessageDialog(null, "Médicament supprimé avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "L'ID doit être un entier positif.", "Erreur", JOptionPane.WARNING_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Erreur lors de la suppression du médicament.", "Erreur SQL", JOptionPane.ERROR_MESSAGE);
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
            new Login();
        });

        bAdmin.addActionListener(e -> {
            dispose();
            new adminGUI();
        });

        bAbout.addActionListener(e -> new AboutWindow());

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
                    // Write header
                    writer.write("Id médicament\tNom\tStock\tPrix\n");
                    // Write table data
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

    private void load() {
        try {
            modelTable.setRowCount(0);
            medicamentC c = new medicamentC();
            allM = c.lister();
            for (medicament m : allM) {
                modelTable.addRow(new Object[]{m.getId_medicament(), m.getNom(), m.getStock(), m.getPrix()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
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
                int x = 10; // Match left padding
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
        new gestionMed();
    }
}