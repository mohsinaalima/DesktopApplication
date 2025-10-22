import javax.swing.*;
import java.awt.*;

public class DesktopApp extends JFrame {
    DesktopApp() {
        setTitle("Desktop Application");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.decode("#ADD8E6")); // light blue

        JLabel heading = new JLabel("MY APPLICATION");
        heading.setFont(new Font("Times New Roman", Font.BOLD, 16));
        heading.setForeground(new Color(139, 69, 19)); // brown
        heading.setBounds(100, 20, 250, 30);
        add(heading);

        JLabel subHeading = new JLabel("OPTIONS");
        subHeading.setFont(new Font("Comic Sans MS", Font.BOLD, 12));
        subHeading.setForeground(Color.GREEN.darker());
        subHeading.setBounds(150, 60, 150, 20);
        add(subHeading);

        // List
        String[] listData = {"Item 1", "Item 2", "Item 3", "Item 4"};
        JList<String> list = new JList<>(listData);
        JScrollPane scrollPane = new JScrollPane(list);
        scrollPane.setBounds(50, 100, 100, 80);
        add(scrollPane);

        // Checkbox group
        CheckboxGroup cbg = new CheckboxGroup();
        Checkbox c1 = new Checkbox("Java", cbg, false);
        Checkbox c2 = new Checkbox("Python", cbg, false);
        c1.setBounds(200, 100, 100, 20);
        c2.setBounds(200, 130, 100, 20);
        add(c1);
        add(c2);

        // Checkbox
        JCheckBox agree = new JCheckBox("I Agree");
        agree.setBounds(200, 180, 100, 20);
        add(agree);

        setVisible(true);
    }




    public static void main(String[] args) {
        new DesktopApp();
    }
}

