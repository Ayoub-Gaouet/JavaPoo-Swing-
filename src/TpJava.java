import javax.swing.*;

public class TpJava extends JFrame {
    TpJava() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(400, 400);
        this.setTitle("Project Poo");
        JButton btnVal = new JButton("Valider");
        this.add(btnVal);
        JButton btnQuit = new JButton("Quitter");
        this.add(btnQuit);
        this.setVisible(true);
    }
}
