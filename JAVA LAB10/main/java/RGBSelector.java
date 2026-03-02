//Aim of the program -Design a GUI application which consists of three Label named as
//Red, Green and blue, three combo boxes which will consist the value from 0 to 255 and
//one button named as show output. The user will select different values from three
//combo boxes. When the user clicks on the button, the panel background will be changed
//accordingly as per the value passed in RGB format.
import javax.swing.*;
import java.awt.*;
public class RGBSelector
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("RGB Color Selector");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        JLabel redLabel = new JLabel("Red:");
        redLabel.setBounds(50, 50, 50, 25);
        JLabel greenLabel = new JLabel("Green:");
        greenLabel.setBounds(50, 90, 50, 25);
        JLabel blueLabel = new JLabel("Blue:");
        blueLabel.setBounds(50, 130, 50, 25);
        frame.add(redLabel);
        frame.add(greenLabel);
        frame.add(blueLabel);
        JComboBox<Integer> red = new JComboBox<>();
        JComboBox<Integer> green = new JComboBox<>();
        JComboBox<Integer> blue = new JComboBox<>();
        for (int i = 0; i <= 255; i++)
        {
            red.addItem(i);
            green.addItem(i);
            blue.addItem(i);
        }
        red.setBounds(120, 50, 60, 25);
        green.setBounds(120, 90, 60, 25);
        blue.setBounds(120, 130, 60, 25);
        frame.add(red);
        frame.add(green);
        frame.add(blue);
        JButton showOutput = new JButton("Show Output");
        showOutput.setBounds(50, 180, 150, 30);
        frame.add(showOutput);
        JPanel colorPanel = new JPanel();
        colorPanel.setBounds(200, 50, 150, 150);
        frame.add(colorPanel);
        showOutput.addActionListener(e ->
        {
            int r = (Integer) red.getSelectedItem();
            int g = (Integer) green.getSelectedItem();
            int b = (Integer) blue.getSelectedItem();
            colorPanel.setBackground(new Color(r, g, b));
        });
        frame.setVisible(true);
    }
}