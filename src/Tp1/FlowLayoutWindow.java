package Tp1;

import javax.swing.*;
import java.awt.*;

public class FlowLayoutWindow extends JFrame {
    public FlowLayoutWindow() {
        this.setTitle("Démonstration - Flow Layout");
        this.setSize(400, 300);
        this.setLayout(new FlowLayout());

        // Ajout de plusieurs boutons pour démonstrer le FlowLayout
        for (int i = 1; i <= 8; i++) {
            JButton btn = new JButton("Bouton " + i);
            this.add(btn);
        }
    }
}

