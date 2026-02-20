/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.GUI.basicComponents.jCheckBox;

/**
 *
 * @author Admin
 */


import javax.swing.*;

/**
 *
 * @author Admin
 */
public class CheckBox1 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("CheckBox Example");
        JPanel p = new JPanel();
        p.setLayout(null);

        JCheckBox cbC = new JCheckBox("C");
        JCheckBox cbCpp = new JCheckBox("C++");
        JCheckBox cbJava = new JCheckBox("Java");
        JCheckBox cbPhp = new JCheckBox("PHP");
        JCheckBox cbPython = new JCheckBox("Python");

        cbC.setBounds(30, 30, 100, 20);
        cbCpp.setBounds(30, 60, 100, 20);
        cbJava.setBounds(30, 90, 100, 20);
        cbPhp.setBounds(30, 120, 100, 20);
        cbPython.setBounds(30, 150, 100, 20);

        p.add(cbC);
        p.add(cbCpp);
        p.add(cbJava);
        p.add(cbPhp);
        p.add(cbPython);

        frame.add(p);
        frame.setSize(300, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
