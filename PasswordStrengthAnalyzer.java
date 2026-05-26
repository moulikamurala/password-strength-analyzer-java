import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.regex.*;

public class PasswordStrengthAnalyzer extends JFrame implements ActionListener {

    JLabel titleLabel;
    JLabel passwordLabel;
    JLabel resultLabel;

    JTextField passwordField;

    JButton checkButton;

    PasswordStrengthAnalyzer() {

        // Window settings
        setTitle("Password Strength Analyzer");
        setSize(450, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Background color
        getContentPane().setBackground(Color.WHITE);

        // Title
        titleLabel = new JLabel("Password Strength Analyzer");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBounds(70, 20, 320, 30);
        add(titleLabel);

        // Password label
        passwordLabel = new JLabel("Enter Password:");
        passwordLabel.setBounds(50, 80, 150, 25);
        add(passwordLabel);

        // Password field
        passwordField = new JTextField();
        passwordField.setBounds(180, 80, 180, 30);
        add(passwordField);

        // Button
        checkButton = new JButton("Check Strength");
        checkButton.setBounds(130, 140, 170, 40);
        checkButton.addActionListener(this);
        add(checkButton);

        // Result label
        resultLabel = new JLabel("");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));
        resultLabel.setBounds(120, 210, 250, 30);
        add(resultLabel);

        setVisible(true);
    }

    // Button click event
    public void actionPerformed(ActionEvent e) {

        String password = passwordField.getText();

        int score = 0;

        // Length check
        if(password.length() >= 8) {
            score++;
        }

        // Uppercase check
        if(Pattern.compile("[A-Z]").matcher(password).find()) {
            score++;
        }

        // Lowercase check
        if(Pattern.compile("[a-z]").matcher(password).find()) {
            score++;
        }

        // Number check
        if(Pattern.compile("[0-9]").matcher(password).find()) {
            score++;
        }

        // Special character check
        if(Pattern.compile("[!@#$%^&*(),.?\":{}|<>]").matcher(password).find()) {
            score++;
        }

        // Strength result
        if(score <= 2) {
            resultLabel.setText("Weak Password");
            resultLabel.setForeground(Color.RED);
        }
        else if(score <= 4) {
            resultLabel.setText("Medium Password");
            resultLabel.setForeground(Color.ORANGE);
        }
        else {
            resultLabel.setText("Strong Password");
            resultLabel.setForeground(Color.GREEN);
        }
    }

    // Main method
    public static void main(String[] args) {
        new PasswordStrengthAnalyzer();
    }
}