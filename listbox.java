package Lab10;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class listbox extends JFrame implements ActionListener {

    JList<String> colorList;
    JButton changeButton;
    JPanel panel;

    public listbox() {

        // Set frame properties
        setTitle("List Box Color Changer");
        setSize(400, 300);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Color names
        String colors[] = {"Red", "Green", "Blue", "Yellow"};

        // Create List Box
        colorList = new JList<>(colors);
        colorList.setVisibleRowCount(4);
        colorList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(colorList);

        // Create Button
        changeButton = new JButton("Change Color");
        changeButton.addActionListener(this);

        // Create Panel
        panel = new JPanel();
        panel.setPreferredSize(new Dimension(200, 100));
        panel.setBackground(Color.WHITE);

        // Add components
        add(scrollPane);
        add(changeButton);
        add(panel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String selectedColor = colorList.getSelectedValue();

        if (selectedColor != null) {

            if (selectedColor.equals("Red"))
                panel.setBackground(Color.RED);

            else if (selectedColor.equals("Green"))
                panel.setBackground(Color.GREEN);

            else if (selectedColor.equals("Blue"))
                panel.setBackground(Color.BLUE);

            else if (selectedColor.equals("Yellow"))
                panel.setBackground(Color.YELLOW);
        }
        else {
            JOptionPane.showMessageDialog(this, "Please select a color!");
        }
    }

    public static void main(String[] args) {
        new listbox();
    }
}