//1. Aim of the program -Design a registration form using Swing with following
// components on it – Label, Textbox, Text area, Checkbox, Radio button and Button, Image.
import javax.swing.*;
public class RegistrationForm
{
    public static void main (String[]args)
    {
        JFrame frame = new JFrame("Registration Form");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        // Labels
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 50, 100, 25);
        frame.add(nameLabel);
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(50, 90, 100, 25);
        frame.add(addressLabel);
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 180, 100, 25);
        frame.add(genderLabel);
        JLabel hobbiesLabel = new JLabel("Hobbies:");
        hobbiesLabel.setBounds(50, 220, 100, 25);
        frame.add(hobbiesLabel);
        // Text Fields
        JTextField nameField = new JTextField();
        nameField.setBounds(150, 50, 150, 25);
        frame.add(nameField);
        // Text Area
        JTextArea addressArea = new JTextArea();
        addressArea.setBounds(150, 90, 150, 70);
        frame.add(addressArea);
        // Radio Buttons
        JRadioButton male = new JRadioButton("Male");
        male.setBounds(150, 180, 70, 25);
        JRadioButton female = new JRadioButton("Female");
        female.setBounds(230, 180, 80, 25);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        frame.add(male);
        frame.add(female);
        // Checkboxes
        JCheckBox reading = new JCheckBox("Reading");
        reading.setBounds(150, 220, 80, 25);
        JCheckBox traveling = new JCheckBox("Traveling");
        traveling.setBounds(230, 220, 100, 25);
        frame.add(reading);
        frame.add(traveling);
        // Button
        JButton submit = new JButton("Submit");
        submit.setBounds(150, 270, 100, 30);
        frame.add(submit);
        // Image (Optional, replace path with your image path)
        ImageIcon icon = new ImageIcon("image.jpg");
        JLabel imageLabel = new JLabel(icon);
        imageLabel.setBounds(50, 320, 100, 100);
        frame.add(imageLabel);
        frame.setVisible(true);
    }}