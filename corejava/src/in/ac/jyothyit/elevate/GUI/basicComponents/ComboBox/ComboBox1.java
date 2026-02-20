/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.GUI.basicComponents.ComboBox;
import javax.swing.*;
/**
 *
 * @author Admin
 */
public class ComboBox1 extends JFrame{
   JPanel p;
   JComboBox combo;
   JLabel lb1;
   public ComboBox1(){
       setTitle("ComboBox1");
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800,700);
        setLayout(null);
         p=(JPanel)getContentPane();
         String Fruits[]={"apple","mago","orange","banana"};
         lb1= new JLabel("Fruits");
         lb1.setBounds(30, 100, 180, 20);
         combo= new JComboBox(Fruits);
         combo.setBounds(120,100,180,20);
         p.add(lb1);
         p.add(combo);
         setVisible(true);    
         
   }
    public static void main(String[] args) {
        new ComboBox1();
    }
    
}
