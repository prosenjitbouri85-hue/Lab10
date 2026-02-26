package Lab10;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class panel extends JFrame implements ActionListener {

    JLabel l1, l2, l3;
    JComboBox<Integer> cbRed, cbGreen, cbBlue;
    JButton btnShow;
    JPanel colorPanel;

    public panel() {

        setTitle("RGB Color Generator");
        setSize(500, 400);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Labels
        l1 = new JLabel("Red");
        l2 = new JLabel("Green");
        l3 = new JLabel("Blue");

        // Create array values from 0 to 255
        Integer values[] = new Integer[256];
        for (int i = 0; i < 256; i++) {
            values[i] = i;
        }

        // ComboBoxes
        cbRed = new JComboBox<>(values);
        cbGreen = new JComboBox<>(values);
        cbBlue = new JComboBox<>(values);

        // Button
        btnShow = new JButton("Show Output");
        btnShow.addActionListener(this);

        // Panel
        colorPanel = new JPanel();
        colorPanel.setPreferredSize(new Dimension(300, 150));
        colorPanel.setBackground(Color.WHITE);

        // Add components
        add(l1);
        add(cbRed);
        add(l2);
        add(cbGreen);
        add(l3);
        add(cbBlue);
        add(btnShow);
        add(colorPanel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        int red = (int) cbRed.getSelectedItem();
        int green = (int) cbGreen.getSelectedItem();
        int blue = (int) cbBlue.getSelectedItem();

        Color selectedColor = new Color(red, green, blue);
        colorPanel.setBackground(selectedColor);
    }

    public static void main(String[] args) {
        new panel();
    }
}