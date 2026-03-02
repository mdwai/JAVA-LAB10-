//Aim of the program -Implement a GUI application which consists of one List Box and one
//button. The list box will have four different color names. When the user will select a color
//from the list box and click on the button, the panel color will be changed to that color.
//Input: Select any color from the list box Output: Panel background color will be
//changed accordingly (Refer GUI picture 2)
import javax.swing.*;
import java.awt.*;

public class ColorSelector
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Color Selector");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        JPanel panel = new JPanel();
        frame.add(panel, BorderLayout.CENTER);
        String[] colors = {"Red", "Green", "Blue", "Yellow"};
        JList<String> colorList = new JList<>(colors);
        panel.add(colorList);
        JButton changeColor = new JButton("Change Color");
        panel.add(changeColor);
        changeColor.addActionListener(e ->
        {
            String selected = colorList.getSelectedValue();
            switch (selected)
            {
                case "Red" -> panel.setBackground(Color.RED);
                case "Green" -> panel.setBackground(Color.GREEN);
                case "Blue" -> panel.setBackground(Color.BLUE);
                case "Yellow" -> panel.setBackground(Color.YELLOW);
            }
        });
        frame.setVisible(true);
    }
}