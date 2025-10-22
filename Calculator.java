import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    JTextField textField;
    double num1 = 0, num2 = 0, result = 0;
    String operator = "";

    Calculator() {
        setTitle("Calculator");
        setSize(350, 450);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        // Display
        textField = new JTextField();
        textField.setBounds(30, 40, 270, 40);
        textField.setEditable(false);
        textField.setHorizontalAlignment(JTextField.RIGHT);
        add(textField);
        
        

        // Buttons
        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "mod", "power", "clear"
        };

        int x = 30, y = 100;
        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setBounds(x, y, 60, 40);
            btn.setFont(new Font("Arial", Font.BOLD, 14));
            btn.addActionListener(this);
            add(btn);
            x += 70;
            if (x > 250) {
                x = 30;
                y += 50;
            }
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();

        // If number or decimal
        if ((s.charAt(0) >= '0' && s.charAt(0) <= '9') || s.equals(".")) {
            textField.setText(textField.getText() + s);
        }

        // Operators
        else if (s.equals("+") || s.equals("-") || s.equals("*") ||
                 s.equals("/") || s.equals("mod") || s.equals("power")) {
            num1 = Double.parseDouble(textField.getText());
            operator = s;
            textField.setText("");
        }

        // Equals
        else if (s.equals("=")) {
            num2 = Double.parseDouble(textField.getText());
            switch (operator) {
                case "+" -> result = num1 + num2;
                case "-" -> result = num1 - num2;
                case "*" -> result = num1 * num2;
                case "/" -> result = num1 / num2;
                case "mod" -> result = num1 % num2;
                case "power" -> result = Math.pow(num1, num2);
            }
            textField.setText(String.valueOf(result));
        }

        // Clear
        else if (s.equals("clear")) {
            textField.setText("");
            num1 = num2 = result = 0;
            operator = "";
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
