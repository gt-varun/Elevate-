package in.ac.jyothyit.elevate.GUI.basicComponents.JRadioButton;
import javax.swing.JFrame;
import java.awt.PopupMenu;
import javax.swing.*;

public class RadioButton1 extends JFrame {
   
    JRadioButton rbMale,rbFemale;
    public RadioButton1(){
        setTitle("RadioButton");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800,700);
        setLayout(null);
         JPanel p;
        p=(JPanel)getContentPane();
        rbMale= new JRadioButton("male");
        rbFemale = new JRadioButton("female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);
        
        rbMale.setBounds(30,30,100,30);
        rbFemale.setBounds(130,30,100,30);
        p.add(rbMale);
        p.add(rbFemale);
        
        setVisible(true);
        
                
    }
    public static void main(String[] args) {
        new RadioButton1();
    }
}
