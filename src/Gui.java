import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Gui extends JFrame implements ActionListener {
        JButton [] bnt  = new JButton[9];
    Gui () {
        setBounds(0,0 , 900,900);
        setTitle("XO game");
        getContentPane().setLayout(new GridLayout(3,3));
        for (int i = 0; i < 9; i++) {
                bnt[i] = new JButton() ;
                bnt[i].setText("");
                bnt[i].addActionListener(this);
                getContentPane().add(bnt[i]);


        }

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new Gui();

    }


    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
