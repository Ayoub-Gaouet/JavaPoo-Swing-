package Tp1;

import javax.swing.*;
import java.awt.*;

public class BorderLayoutWindow extends JFrame {
    public BorderLayoutWindow() {
        this.setTitle("Démonstration - Border Layout");
        this.setSize(400, 300);
        this.setLayout(new BorderLayout(5, 5));

        // Ajout de composants dans les 5 zones du BorderLayout
        JButton btnNorth = new JButton("NORTH");
        JButton btnSouth = new JButton("SOUTH");
        JButton btnEast = new JButton("EAST");
        JButton btnWest = new JButton("WEST");
        JButton btnCenter = new JButton("CENTER");

        this.add(btnNorth, BorderLayout.NORTH);
        this.add(btnSouth, BorderLayout.SOUTH);
        this.add(btnEast, BorderLayout.EAST);
        this.add(btnWest, BorderLayout.WEST);
        this.add(btnCenter, BorderLayout.CENTER);
    }
}

