package in.ac.jyothyit.elevate.GUI.Table;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SelectRow extends JFrame {
    JPanel p;
    JTable table;
    JScrollPane sp;

    public SelectRow() {
        setTitle("table1");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 700);
        setLayout(null);

        String[] columnNames = {"USN", "NAME", "GENDER", "AGE"};
        Object[][] data = {
            {"CS101", "JHONN", "M", 20},
            {"CS102", "Sena", "M", 20},
            {"CS103", "Rena", "F", 20},
            {"CS104", "Kate", "M", 22},
            {"CS105", "JHONN", "M", 20},
            {"CS106", "Sena", "M", 20},
            {"CS107", "Rena", "F", 20},
            {"CS108", "Kate", "M", 22},
        };

        // Create table with DefaultTableModel
        DefaultTableModel model = new DefaultTableModel(data, columnNames);
        table = new JTable(model);

        sp = new JScrollPane(table);
        sp.setBounds(30, 30, 500, 200);
        add(sp);

        // Labels
        JLabel lblUsn = new JLabel("USN:");
        JLabel lblName = new JLabel("Name:");
        JLabel lblGender = new JLabel("Gender:");
        JLabel lblAge = new JLabel("Age:");

        lblUsn.setBounds(30, 250, 80, 20);
        lblName.setBounds(30, 280, 80, 20);
        lblGender.setBounds(30, 310, 80, 20);
        lblAge.setBounds(30, 340, 80, 20);

        add(lblUsn);
        add(lblName);
        add(lblGender);
        add(lblAge);

        // TextFields
        JTextField txtUSN = new JTextField();
        JTextField txtName = new JTextField();
        JTextField txtGender = new JTextField();
        JTextField txtAge = new JTextField();

        txtUSN.setBounds(120, 250, 150, 20);
        txtName.setBounds(120, 280, 150, 20);
        txtGender.setBounds(120, 310, 150, 20);
        txtAge.setBounds(120, 340, 150, 20);

        add(txtUSN);
        add(txtName);
        add(txtGender);
        add(txtAge);

        // Add MouseListener for JTable
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowIndex = table.getSelectedRow();
                txtUSN.setText(model.getValueAt(rowIndex, 0).toString());
                txtName.setText(model.getValueAt(rowIndex, 1).toString());
                txtGender.setText(model.getValueAt(rowIndex, 2).toString());
                txtAge.setText(model.getValueAt(rowIndex, 3).toString());
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new SelectRow();
    }
}