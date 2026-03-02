//2. Aim of the program -Write a GUI program in Java with three Labels –
//Enter the First Number, Enter the Second Number, Result, and three text fields for -
//first number, second number and result and four buttons - Add, Sub, multiply and
// reset as shown below. On clicking of  any  of these buttons,
// the corresponding operation should be performed with input1 and input2 and the result should be
// displayed in the result box. Input: First and second number Output:
// Appropriate result will be displayed in the result text field (Refer GUI picture 1)
import javax.swing.*;

public class CalculatorGUI
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Simple Calculator");
        frame.setSize(400, 250);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel label1 = new JLabel("Enter First Number:");
        label1.setBounds(50, 30, 150, 25);
        frame.add(label1);
        JLabel label2 = new JLabel("Enter Second Number:");
        label2.setBounds(50, 60, 150, 25);
        frame.add(label2);
        JLabel label3 = new JLabel("Result:");
        label3.setBounds(50, 90, 150, 25);
        frame.add(label3);
        JTextField num1 = new JTextField();
        num1.setBounds(200, 30, 100, 25);
        frame.add(num1);
        JTextField num2 = new JTextField();
        num2.setBounds(200, 60, 100, 25);
        frame.add(num2);
        JTextField result = new JTextField();
        result.setBounds(200, 90, 100, 25);
        result.setEditable(false);
        frame.add(result);
        JButton add = new JButton("Add");
        add.setBounds(50, 130, 70, 25);
        JButton sub = new JButton("Sub");
        sub.setBounds(130, 130, 70, 25);
        JButton mul = new JButton("Multiply");
        mul.setBounds(210, 130, 90, 25);
        JButton reset = new JButton("Reset");
        reset.setBounds(310, 130, 70, 25);
        frame.add(add);
        frame.add(sub);
        frame.add(mul);
        frame.add(reset);
        // Action listeners
        add.addActionListener(e -> result.setText(String.valueOf(
                Integer.parseInt(num1.getText()) + Integer.parseInt(num2.getText())
        )));
        sub.addActionListener(e -> result.setText(String.valueOf(
                Integer.parseInt(num1.getText()) - Integer.parseInt(num2.getText())
        )));
        mul.addActionListener(e -> result.setText(String.valueOf(
                Integer.parseInt(num1.getText()) * Integer.parseInt(num2.getText())
        )));
        reset.addActionListener(e ->
        {
            num1.setText("");
            num2.setText("");
            result.setText("");
        });
        frame.setVisible(true);
    }
}