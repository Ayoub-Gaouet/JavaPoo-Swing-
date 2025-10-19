import Tp2.GProfils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FenetrePrincipale extends JFrame {
    public FenetrePrincipale() {
        setTitle("Fenêtre Principale");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();

        // Menu Disposition
        JMenu menuDisposition = new JMenu("Disposition");
        JMenuItem flowItem = new JMenuItem("Flow");
        JMenuItem gridItem = new JMenuItem("Grid");
        JMenuItem borderItem = new JMenuItem("Border");

        flowItem.addActionListener(e -> {
            Tp1.FlowLayoutWindow win = new Tp1.FlowLayoutWindow();
            win.setVisible(true);
        });
        gridItem.addActionListener(e -> {
            Tp1.GridLayoutWindow win = new Tp1.GridLayoutWindow();
            win.setVisible(true);
        });
        borderItem.addActionListener(e -> {
            Tp1.BorderLayoutWindow win = new Tp1.BorderLayoutWindow();
            win.setVisible(true);
        });

        menuDisposition.add(flowItem);
        menuDisposition.add(gridItem);
        menuDisposition.add(borderItem);

        // Menu Gestion de profil
        JMenu menuProfile = new JMenu("Gestion de profil");
        JMenuItem profileItem = new JMenuItem("Ouvrir gestion de profil");
        profileItem.addActionListener(e -> new GProfils());
        menuProfile.add(profileItem);

        menuBar.add(menuDisposition);
        menuBar.add(menuProfile);

        setJMenuBar(menuBar);
        setVisible(true);
    }

    public static void main(String[] args) {
        new FenetrePrincipale();
    }
}
