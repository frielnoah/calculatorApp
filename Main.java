import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        final double[] num1 = { 0 }; // Store the first number
        final String[] operator = { "" }; // Store the operator
        final boolean[] startNew = { true }; // Start a new number after operator

        // Create The Window
        JFrame frame = new JFrame("Java App");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));

        // Create the display field
        JTextField display = new JTextField();
        display.setEditable(false); // cannot edit directly
        display.setHorizontalAlignment(JTextField.RIGHT); // Numbers Allign To The Right
        display.setFont(new Font("Arial", Font.BOLD, 24)); // Make text bigger
        display.setOpaque(true);
        display.setBackground(Color.gray);
        display.setForeground(Color.white);

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+"
        };

        // Add Buttons to the panel
        for (String text : buttons) {
            if (text == "/" || text == "*" || text == "-" || text == "+") {
                CircularButton button = new CircularButton(text);
                button.setFont(new Font("Arial", Font.BOLD, 20));
                button.setBackground(Color.ORANGE);
                button.setForeground(Color.BLACK);
                panel.add(button);
            } else {
                CircularButton button = new CircularButton(text);
                button.setFont(new Font("Arial", Font.BOLD, 20));
                button.setBackground(Color.DARK_GRAY);
                button.setForeground(Color.WHITE);

                button.addActionListener(e -> {
                    String cmd = e.getActionCommand(); // Text of the button pressed

                    if ("0123456789.".contains(cmd)) {
                        // If it's a number or decimal point
                        if (startNew[0]) {
                            display.setText(cmd);
                            startNew[0] = false;
                        } else {
                            display.setText(display.getText() + cmd);
                        }
                    } else if ("/-*+".contains(cmd)) {
                        // If an operator is pressed
                        operator[0] = cmd;
                        num1[0] = Double.parseDouble(display.getText());
                        startNew[0] = true;
                    } else if ("=".equals(cmd)) {
                        // If equals is pressed
                        double num2 = Double.parseDouble(display.getText());
                        double result = 0;

                        switch (operator[0]) {
                            case "+":
                                result = num1[0] + num2;
                                break;
                            case "-":
                                result = num1[0] - num2;
                                break;
                            case "*":
                                result = num1[0] * num2;
                                break;
                            case "/":
                                result = num1[0] / num2;
                                break;
                        }

                        display.setText("" + result);
                        startNew[0] = true;
                    }
                });
                panel.add(button);
            }

        }

        // Add a clear button at the bottom
        RoundedButton clearButton = new RoundedButton("Clear", 20);
        clearButton.setFont(new Font("Arial", Font.BOLD, 20));
        clearButton.setBackground(Color.gray);
        clearButton.setForeground(Color.white);
        clearButton.addActionListener(e -> {
            display.setText("");
            num1[0] = 0;
            operator[0] = "";
            startNew[0] = true;
        });

        // Create a backspace button at the bottom
        RoundedButton backspaceButton = new RoundedButton("<-", 20);
        backspaceButton.setFont(new Font("Arial", Font.BOLD, 20));
        backspaceButton.setBackground(Color.gray);
        backspaceButton.setForeground(Color.white);
        backspaceButton.addActionListener(e -> {
            String text = display.getText();
            if (text.length() > 0) {
                // Remove last character
                display.setText(text.substring(0, text.length() - 1));
            }
        });

        JPanel southPanel = new JPanel();
        southPanel.setLayout(new GridLayout(1, 1, 5, 5));

        southPanel.add(clearButton);
        southPanel.add(backspaceButton);

        frame.add(display, BorderLayout.NORTH); // Add display to the top of the frame
        frame.add(panel, BorderLayout.CENTER); // Add buttons to center of display
        frame.add(southPanel, BorderLayout.SOUTH);
        frame.setVisible(true);

        // Set the colors for the calculator
        frame.setBackground(Color.black);
        display.setBackground(Color.black);
        panel.setBackground(Color.black);
        southPanel.setBackground(Color.black);

    }
}
