import javax.swing.*;
import java.awt.*;

public class MaFenetre extends JFrame {
    public MaFenetre (){
        super ("Ma premiere fenetre") ;
        setSize (300, 150) ;
        Container c = getContentPane() ;
        String[] lettres = {"a", "b", "c", "d", "e", "f", "g", "h","i", "j" } ;
        JList liste = new JList(lettres) ;
        c.add(liste);
    }
}
