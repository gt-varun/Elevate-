/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.GUI.basicComponents.TextArea;

import javax.swing.*;

public class TextArea1 extends JFrame {
    JPanel p;
      public TextArea1(){
               setTitle("RdioButton");
        setSize(500, 400);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        p=(JPanel)getContentPane();
        JTextArea ta = new JTextArea();
        ta.setBounds(30, 30, 200, 100 );
        ta.setLineWrap(true);
        p.add(ta);
        setVisible(true);
      }
         public static void main(String[] args){
       new TextArea1();

         }      

    
}