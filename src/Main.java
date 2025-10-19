import javax.swing.*;


public class Main {
    public static void main(String[] args) {
        System.out.printf("Starting Project Poo...\n");
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setTitle("Project Poo");
        JButton btn = new JButton("Valider");
        frame.add(btn);
        frame.setVisible(true);

    }
}