import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import nl.captcha.Captcha;

public class CaptchaApp {
    public static void main(String[] args) {
        // Generate CAPTCHA
        Captcha captcha = new Captcha.Builder(200, 50)
                .addText()
                .addBackground()
                .addNoise()
                .addBorder()
                .build();

        // Save CAPTCHA image to a temporary file
        BufferedImage captchaImage = captcha.getImage();
        File captchaFile = new File("captcha.png");
        try {
            ImageIO.write(captchaImage, "png", captchaFile);
        } catch (IOException e) {
            System.err.println("Error saving CAPTCHA image: " + e.getMessage());
            return;
        }

        // Create GUI
        JFrame frame = new JFrame("CAPTCHA Validation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLayout(new BorderLayout());

        JLabel captchaLabel = new JLabel(new ImageIcon(captchaImage));
        frame.add(captchaLabel, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new FlowLayout());
        JLabel inputLabel = new JLabel("Enter CAPTCHA:");
        JTextField inputField = new JTextField(10);
        JButton submitButton = new JButton("Submit");
        inputPanel.add(inputLabel);
        inputPanel.add(inputField);
        inputPanel.add(submitButton);
        frame.add(inputPanel, BorderLayout.SOUTH);

        // Add action listener for the submit button
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String userInput = inputField.getText();
                if (captcha.isCorrect(userInput)) {
                    JOptionPane.showMessageDialog(frame, "Validation successful! You are not a bot.");
                } else {
                    JOptionPane.showMessageDialog(frame, "Validation failed! Please try again.");
                }
            }
        });

        frame.setVisible(true);
    }
}