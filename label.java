package Lab10;

import javax.swing.*;
import java.awt.event.*;

public class label extends JFrame implements ActionListener {

    JLabel l1, l2, l3;
    JTextField t1, t2, t3;
    JButton b1, b2, b3, b4;

    public label() {

        // Frame settings
        setTitle("Simple Calculator");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Labels
        l1 = new JLabel("Enter the First Number:");
        l1.setBounds(30, 30, 180, 30);
        add(l1);

        l2 = new JLabel("Enter the Second Number:");
        l2.setBounds(30, 70, 180, 30);
        add(l2);

        l3 = new JLabel("Result:");
        l3.setBounds(30, 110, 100, 30);
        add(l3);

        // Text Fields
        t1 = new JTextField();
        t1.setBounds(220, 30, 120, 30);
        add(t1);

        t2 = new JTextField();
        t2.setBounds(220, 70, 120, 30);
        add(t2);

        t3 = new JTextField();
        t3.setBounds(220, 110, 120, 30);
        t3.setEditable(false);   // Result field should not be edited
        add(t3);

        // Buttons
        b1 = new JButton("Add");
        b1.setBounds(30, 170, 80, 30);
        add(b1);

        b2 = new JButton("Sub");
        b2.setBounds(120, 170, 80, 30);
        add(b2);

        b3 = new JButton("Multiply");
        b3.setBounds(210, 170, 100, 30);
        add(b3);

        b4 = new JButton("Reset");
        b4.setBounds(150, 210, 80, 30);
        add(b4);

        // Add ActionListener
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        setVisible(true);
    }

    // Event Handling
    public void actionPerformed(ActionEvent e) {

        try {
            double num1 = Double.parseDouble(t1.getText());
            double num2 = Double.parseDouble(t2.getText());
            double result = 0;

            if (e.getSource() == b1) {
                result = num1 + num2;
            }
            else if (e.getSource() == b2) {
                result = num1 - num2;
            }
            else if (e.getSource() == b3) {
                result = num1 * num2;
            }
            else if (e.getSource() == b4) {
                t1.setText("");
                t2.setText("");
                t3.setText("");
                return;
            }

            t3.setText(String.valueOf(result));
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        }
    }

    public static void main(String[] args) {
        new label();
    }
}