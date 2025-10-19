package Tp2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GProfils extends JFrame {

    JLabel lb_nom,lb_prenom,lb_pseudo,lb_help;
    JTextField tf_nom,tf_prenom,tf_pseudo;
    JButton btn_valider;

    JList jl;
    JSplitPane jsp;
    DefaultListModel model;
    JTabbedPane jtp;

    public GProfils(){
        this.setTitle("Gestion profils");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800,400);

        lb_nom=new JLabel("Nom");
        tf_nom=new JTextField(15);// 15 * M
        tf_nom.setText("Saisir le nom");
        lb_prenom=new JLabel("Prenom");
        tf_prenom=new JTextField(15);
        lb_pseudo=new JLabel("Pseudo");
        tf_pseudo=new JTextField(15);// 15 * M
        btn_valider=new JButton("Valider");

        JPanel pn=new JPanel();
        pn.setLayout(new FlowLayout());
        pn.add(lb_nom);
        pn.add(tf_nom);
        pn.add(lb_prenom);
        pn.add(tf_prenom);
        pn.add(lb_pseudo);
        pn.add(tf_pseudo);
        pn.add(btn_valider);

        lb_help=new JLabel("HELP:");
        this.add(lb_help,BorderLayout.SOUTH);

        this.setLayout(new BorderLayout());
        this.add(pn,BorderLayout.NORTH);

        jsp = new JSplitPane();

        model = new DefaultListModel();

        jl = new JList(model);
        jl.setPreferredSize(new Dimension(200,0));
        jsp.setLeftComponent(jl);

        jtp = new JTabbedPane();


        jsp.setRightComponent(jtp);

        this.add(jsp,BorderLayout.CENTER);

        this.setVisible(true);

        //Evenement
        btn_valider.addActionListener(new ActionListener() {
            //classe anonyme
            @Override
            public void actionPerformed(ActionEvent e) {
                String pseudo = tf_pseudo.getText();
                model.addElement(pseudo);
                JOptionPane.showMessageDialog(GProfils.this,"DONE");
            }
        });
    }
}
