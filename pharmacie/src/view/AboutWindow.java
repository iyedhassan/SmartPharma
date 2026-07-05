package view;

import javax.swing.*;
import java.awt.*;

public class AboutWindow extends JFrame {

    public AboutWindow() {
        setTitle("À propos de l'application");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTextArea description = new JTextArea(
                "ISIMG PHARMACY est une application de gestion de pharmacie.\n\n" +
                        "- Connexion sécurisée pour les administrateurs et les pharmaciens\n" +
                        "- Gestion des médicaments, commandes, et inventaires\n" +
                        "- Interface simple et intuitive\n\n" +
                        "Développée pour améliorer la gestion quotidienne en pharmacie."
        );
        description.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        description.setEditable(false);
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setMargin(new Insets(15, 15, 15, 15));

        add(new JScrollPane(description));
        setVisible(true);
    }
}
