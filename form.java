package Lab10;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class form extends JFrame {

    public form() {


        setTitle("Registration Form");
        setSize(500, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        ImageIcon icon = new ImageIcon("profile.png"); // Keep image in project folder
        JLabel imgLabel = new JLabel(icon);
        imgLabel.setBounds(180, 10, 120, 120);
        add(imgLabel);


        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 150, 100, 30);
        add(nameLabel);


        JTextField nameField = new JTextField();
        nameField.setBounds(150, 150, 200, 30);
        add(nameField);


        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 200, 100, 30);
        add(emailLabel);


        JTextField emailField = new JTextField();
        emailField.setBounds(150, 200, 200, 30);
        add(emailField);


        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(50, 250, 100, 30);
        add(addressLabel);


        JTextArea addressArea = new JTextArea();
        addressArea.setBounds(150, 250, 200, 60);
        add(addressArea);


        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 330, 100, 30);
        add(genderLabel);


        JRadioButton male = new JRadioButton("Male");
        male.setBounds(150, 330, 80, 30);

        JRadioButton female = new JRadioButton("Female");
        female.setBounds(230, 330, 100, 30);

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        add(male);
        add(female);


        JLabel hobbyLabel = new JLabel("Hobbies:");
        hobbyLabel.setBounds(50, 380, 100, 30);
        add(hobbyLabel);


        JCheckBox reading = new JCheckBox("Reading");
        reading.setBounds(150, 380, 100, 30);

        JCheckBox sports = new JCheckBox("Sports");
        sports.setBounds(250, 380, 100, 30);

        add(reading);
        add(sports);


        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(180, 450, 120, 40);
        add(submitBtn);


        submitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Registration Successful!");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new form();
    }
}