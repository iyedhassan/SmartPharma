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

import Controller.stockC;
import model.beans.stock1;

public class GestionStock extends JFrame {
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
    private JTextField tqteS;
    private JTextField tnom;
    private JTextField tstock;
    private JLabel titleLabel;
    private JLabel stock;
    private JLabel nom;
    private JLabel qteS;
    private DefaultTableModel modelTable;
    private JTable tableS;
    private List<stock1> allS;
    private int lastRow = -1;

    public GestionStock() {
        setTitle("Gestion de Stock");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 540);
        setLocationRelativeTo(null);

        // Content Pane with Background
        BackgroundPanel backgroundPanel = new BackgroundPanel("images/bg2.jpg");
        backgroundPanel.setLayout(new BorderLayout());
        setContentPane(backgroundPanel);

        // ===================== PANNEAU GAUCHE =====================
        lP = new JPanel();
        lP.setOpaque(false);
        lP.setLayout(new BorderLayout());
        lP.setPreferredSize(new Dimension(400, 540));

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

        titleLabel = new JLabel("Gestion de Stock");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        titlePanel.add(titleLabel);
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

        stock = new JLabel("ID de Stock");
        stock.setFont(labelFont);
        stock.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        contentPanel.add(stock, gbc);
        tstock = new RoundedTextField("Entrez l'ID du stock");
        tstock.setPreferredSize(new Dimension(200, 30));
        gbc.gridx = 1;
        contentPanel.add(tstock, gbc);

        nom = new JLabel("Nom");
        nom.setFont(labelFont);
        nom.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 1;
        contentPanel.add(nom, gbc);
        tnom = new RoundedTextField("Entrez le nom");
        tnom.setPreferredSize(new Dimension(200, 30));
        gbc.gridx = 1;
        contentPanel.add(tnom, gbc);

        qteS = new JLabel("Quantité de Stock");
        qteS.setFont(labelFont);
        qteS.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 2;
        contentPanel.add(qteS, gbc);
        tqteS = new RoundedTextField("Entrez la quantité");
        tqteS.setPreferredSize(new Dimension(200, 30));
        gbc.gridx = 1;
        contentPanel.add(tqteS, gbc);

        // Boutons
        bAjouter = new RoundedButton("Ajouter");
        bModifier = new RoundedButton("Modifier");
        bSupprimer = new RoundedButton("Supprimer");
        bEnregistrer = new RoundedButton("Enregistrer");
        bFermer = new RoundedButton("Fermer");
        bAdmin = new RoundedButton("Admin");
        bDeconnecter = new RoundedButton("Déconnexion");
        bAbout = new RoundedButton("À propos");
        bImprimer = new RoundedButton("Imprimer");

        RoundedButton[] buttons = { bAjouter, bModifier, bSupprimer, bEnregistrer, bFermer, bAdmin, bDeconnecter, bAbout };

        int row = 3;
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

        lP.add(contentPanel, BorderLayout.CENTER);
        backgroundPanel.add(lP, BorderLayout.WEST);

        // ===================== PANNEAU DROIT =====================
        rP = new JPanel();
        rP.setOpaque(false);
        rP.setLayout(new BorderLayout());
        rP.setPreferredSize(new Dimension(400, 540));

        // Table
        modelTable = new DefaultTableModel(new Object[][]{}, new String[]{"Id Stock", "Nom", "Quantité de Stock"});
        load();
        tableS = new JTable(modelTable) {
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
        tableS.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tableS.setRowHeight(25);
        tableS.setGridColor(new Color(211, 211, 211));
        tableS.setShowGrid(true);
        tableS.setOpaque(true);
        tableS.setBackground(Color.WHITE);
        tableS.setForeground(Color.BLACK);

        // Column Alignments
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        DefaultTableCellRenderer leftRenderer = new DefaultTableCellRenderer();
        leftRenderer.setHorizontalAlignment(SwingConstants.LEFT);
        tableS.getColumnModel().getColumn(0).setCellRenderer(centerRenderer); // Id Stock
        tableS.getColumnModel().getColumn(1).setCellRenderer(leftRenderer);   // Nom
        tableS.getColumnModel().getColumn(2).setCellRenderer(centerRenderer); // Quantité de Stock

        // Custom Header
        JTableHeader header = tableS.getTableHeader();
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
                ((JLabel) c).setHorizontalAlignment(column == 1 ? SwingConstants.LEFT : SwingConstants.CENTER);
                return c;
            }
        });

        // Hover Effect
        tableS.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int row = tableS.rowAtPoint(e.getPoint());
                if (row != lastRow) {
                    if (lastRow != -1 && !tableS.isRowSelected(lastRow)) {
                        tableS.repaint(tableS.getCellRect(lastRow, 0, true));
                    }
                    lastRow = row;
                    if (row != -1 && !tableS.isRowSelected(row)) {
                        tableS.repaint(tableS.getCellRect(row, 0, true));
                    }
                }
            }
        });
        tableS.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                if (lastRow != -1 && !tableS.isRowSelected(lastRow)) {
                    tableS.repaint(tableS.getCellRect(lastRow, 0, true));
                    lastRow = -1;
                }
            }
        });
        tableS.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected && row == tableS.rowAtPoint(tableS.getMousePosition())) {
                    c.setBackground(new Color(230, 240, 240));
                }
                return c;
            }
        });

        // Scroll Pane
        JScrollPane scrollPane = new JScrollPane(tableS);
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

        rP.add(scrollPane, BorderLayout.CENTER);
        rP.add(buttonPanel, BorderLayout.SOUTH);
        backgroundPanel.add(rP, BorderLayout.CENTER);

        setIconImage(new ImageIcon("images/pict.png").getImage());
        setVisible(true);

        // ===================== ACTIONS =====================
        bAjouter.addActionListener(e -> {
            try {
                String tstock1 = tstock.getText().trim();
                String tnom1 = tnom.getText().trim();
                String tqteS1 = tqteS.getText().trim();

                if (tstock1.isEmpty() || tnom1.isEmpty() || tqteS1.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Tous les champs sont obligatoires.", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(tstock1);
                if (id <= 0) throw new NumberFormatException();

                if (!tnom1.matches("[a-zA-ZéèàçêîïâôùÉÈÀÇÊÎÏÂÔÙ\\s-]+")) {
                    JOptionPane.showMessageDialog(null, "Le nom doit contenir uniquement des lettres", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int qte = Integer.parseInt(tqteS1);
                if (qte < 0) throw new NumberFormatException();

                stockC c = new stockC();
                c.ajout(new stock1(id, tnom1, qte));
                JOptionPane.showMessageDialog(null, "Stock ajouté avec succès", "Succès", JOptionPane.INFORMATION_MESSAGE);
                load();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "ID ou quantité invalide (doit être un entier positif)", "Erreur", JOptionPane.WARNING_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout en base de données", "Erreur SQL", JOptionPane.ERROR_MESSAGE);
            }
        });

        bModifier.addActionListener(e -> {
            try {
                String tstock1 = tstock.getText().trim();
                if (tstock1.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "L'ID est requis.", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(tstock1);
                if (id <= 0) throw new NumberFormatException();

                String nom = tnom.getText().trim();
                String qteStr = tqteS.getText().trim();

                String nomV = null;
                int qteV = -1;

                if (!nom.isEmpty()) {
                    if (!nom.matches("[a-zA-ZéèàçêîïâôùÉÈÀÇÊÎÏÂÔÙ\\s-]+")) {
                        JOptionPane.showMessageDialog(null, "Nom invalide", "Erreur", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    nomV = nom;
                }

                if (!qteStr.isEmpty()) {
                    int q = Integer.parseInt(qteStr);
                    if (q < 0) throw new NumberFormatException();
                    qteV = q;
                }

                if (nomV == null && qteV == -1) {
                    JOptionPane.showMessageDialog(null, "Aucune donnée à modifier.", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                stockC c = new stockC();
                c.modifier(new stock1(id, nomV, qteV));
                JOptionPane.showMessageDialog(null, "Stock modifié avec succès", "Succès", JOptionPane.INFORMATION_MESSAGE);
                load();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "ID ou quantité invalide (doit être un entier positif)", "Erreur", JOptionPane.WARNING_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Erreur lors de la mise à jour", "Erreur SQL", JOptionPane.ERROR_MESSAGE);
            }
        });

        bSupprimer.addActionListener(e -> {
            try {
                String tstock1 = tstock.getText().trim();
                if (tstock1.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "L'ID du stock doit être renseigné.", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(tstock1);
                if (id <= 0) throw new NumberFormatException();

                int choix = JOptionPane.showConfirmDialog(null, "Êtes-vous sûr de vouloir supprimer ce stock ?", "Confirmation de suppression", JOptionPane.YES_NO_OPTION);
                if (choix == JOptionPane.YES_OPTION) {
                    stockC c = new stockC();
                    c.supprimer(id);
                    JOptionPane.showMessageDialog(null, "Stock supprimé avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                    load();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "L'ID doit être un entier positif.", "Erreur", JOptionPane.WARNING_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Erreur lors de la suppression du stock.", "Erreur SQL", JOptionPane.ERROR_MESSAGE);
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

        bAdmin.addActionListener(e -> {
            dispose();
            new adminGUI().setVisible(true);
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
                    writer.write("Id Stock\tNom\tQuantité de Stock\n");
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
            stockC c = new stockC();
            allS = c.lister();
            for (stock1 m : allS) {
                modelTable.addRow(new Object[]{m.getStock(), m.getNom(), m.getQteS()});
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
        button.setMaximumSize(new Dimension(200, 40));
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
            setTitle("À propos de la Partie Admin");
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JPanel panel = new JPanel();
            panel.setLayout(new BorderLayout());

            JTextArea textArea = new JTextArea();
            textArea.setText("Partie Admin :\n\n"
                    + "Cette interface permet à l'administrateur de gérer efficacement les stocks.\n\n"
                    + "Fonctionnalités principales :\n"
                    + "- Ajouter un nouveau stock avec un ID, un nom et une quantité.\n"
                    + "- Modifier les informations d'un stock existant.\n"
                    + "- Supprimer un stock de la base de données.\n"
                    + "- Consulter la liste complète des stocks.\n\n"
                    + "L'administrateur peut également naviguer vers d'autres sections via les boutons 'Déconnexion' et 'Admin'.");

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
        SwingUtilities.invokeLater(GestionStock::new);
    }
}