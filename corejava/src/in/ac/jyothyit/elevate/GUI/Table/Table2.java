/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.GUI.Table;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Admin
 */
public class Table2 extends JFrame {
    JTable table;
    JPanel p;
    JScrollPane sp;
    DefaultTableModel model;
    public Table2(){
    setTitle("table2");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800,700);
        setLayout(null);
        String[] columnNames={"USN","NAME","GENDER","AGE"};
        Object[][] data={
            {"CS101","JHONN","M",20},
             {"CS102","sena","M",20},
              {"CS103","rena","f",20},
               {"CS104","kate","M",22},
                {"CS105","JHONN","M",20},
             {"CS106","sena","M",20},
              {"CS107","rena","f",20},
               {"CS108","kate","M",22},
                {"CS101","JHONN","M",20},
             {"CS102","sena","M",20},
              {"CS103","rena","f",20},
               {"CS104","kate","M",22},
                {"CS105","JHONN","M",20},
             {"CS106","sena","M",20},
              {"CS107","rena","f",20},
               {"CS108","kate","M",22},
        };
        model = new DefaultTableModel(data,columnNames);
        table = new JTable(model);
         p=(JPanel)getContentPane();
        sp = new JScrollPane(table);
        sp.setBounds(30, 30, 300, 150);
        p.add(sp);
        setVisible(true);
        
        
    }
    public static void main(String[] args) {
        new Table2();
    }
            
}
