package Tp1;

import javax.swing.*;
import java.awt.*;

public class GridLayoutWindow extends JFrame {
    public GridLayoutWindow() {
        this.setTitle("Démonstration - Grid Layout");
        this.setSize(400, 300);
        this.setLayout(new GridLayout(3, 3, 5, 5));

        // Ajout de boutons dans une grille 3x3
        for (int i = 1; i <= 8; i++) {
            JButton btn = new JButton("Bouton " + i);
            this.add(btn);
        }
    }
}
