
import javax.swing.*;
import java.awt.*;

public class JavaSwingGame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainPage::new);
    }
}

class MainPage extends JFrame {
    MainPage() {
        setTitle("DSU EID CHALLENGE");
        setSize(576, 360);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        
        ImageIcon background = new ImageIcon("main.jpg");
        JLabel backgroundLabel = new JLabel(background);
        backgroundLabel.setBounds(0, 0, 576, 360);
        add(backgroundLabel);

        
        JLabel label = new JLabel("DSU Eid Challenge!", SwingConstants.CENTER);
        label.setBounds(150, 50, 300, 50);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Georgia", Font.BOLD, 24));
        backgroundLabel.add(label);

        
        JButton startButton = new JButton("Start");
        startButton.setBounds(238, 150, 100, 40);
        backgroundLabel.add(startButton);

        
        JButton exitButton = new JButton("Exit");
        exitButton.setBounds(238, 200, 100, 40);
        backgroundLabel.add(exitButton);

        
        startButton.addActionListener(e -> {
            dispose();
            new Round1();
        });

        
        exitButton.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}

class Round1 extends JFrame {
    Round1() {
        setTitle("Round 1 - Picture Puzzle");
        setSize(626, 376);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

       
        ImageIcon commonBackground = new ImageIcon("bg.jpg");
        JLabel backgroundLabel = new JLabel(commonBackground);
        backgroundLabel.setBounds(0, 0, 626, 376);
        add(backgroundLabel);

        
        JLabel heading = new JLabel("Picture Puzzle", SwingConstants.CENTER);
        heading.setBounds(100, 30, 426, 50); 
        heading.setForeground(Color.YELLOW);
        heading.setFont(new Font("Georgia", Font.BOLD, 30)); 
        backgroundLabel.add(heading);

        
        JLabel prompt = new JLabel("Guess the sequence (1-4):", SwingConstants.CENTER);
        prompt.setBounds(163, 100, 300, 30);
        prompt.setForeground(Color.WHITE);
        prompt.setFont(new Font("Georgia", Font.BOLD, 20));
        backgroundLabel.add(prompt);

        
        ImageIcon image1 = new ImageIcon("puzzle2.jpg"); 
        ImageIcon image2 = new ImageIcon("puzzle1.jpg"); 

        
        JLabel imageLabel1 = new JLabel(image1);
        JLabel imageLabel2 = new JLabel(image2);

        
        int imageWidth = 150; 
        int totalWidth = 2 * imageWidth + 20;

        int xStart = (626 - totalWidth) / 2;

        
        imageLabel1.setBounds(xStart, 150, imageWidth, 100);
        backgroundLabel.add(imageLabel1);

        
        imageLabel2.setBounds(xStart + imageWidth + 20, 150, imageWidth, 100); 
        backgroundLabel.add(imageLabel2);

        
        JTextField answerField = new JTextField();
        answerField.setBounds(163, 270, 300, 30); 
        backgroundLabel.add(answerField);

        
        JButton submitButton = new JButton("Submit");
        submitButton.setBounds(263, 310, 100, 40); 
        backgroundLabel.add(submitButton);

        submitButton.addActionListener(e -> {
            String answer = answerField.getText().trim();
            if (answer.equals("4321")) {
                JOptionPane.showMessageDialog(this, "Correct! Proceeding to Round 2.");
                dispose();
                new Round2();
            } else {
                JOptionPane.showMessageDialog(this, "Wrong answer! Better Luck Next Time.");
                dispose();
                new MainPage();
            }
        });

        setVisible(true);
    }
}




class Round2 extends JFrame {
    Round2() {
        setTitle("Round 2 - Riddle");
        setSize(626, 376);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        
        ImageIcon commonBackground = new ImageIcon("bg.jpg");
        JLabel backgroundLabel = new JLabel(commonBackground);
        backgroundLabel.setBounds(0, 0, 626, 376);
        add(backgroundLabel);

        
        JLabel heading = new JLabel("Riddle Round", SwingConstants.CENTER);
        heading.setBounds(100, 30, 426, 50);
        heading.setForeground(Color.YELLOW);
        heading.setFont(new Font("Georgia", Font.BOLD, 30)); 
        backgroundLabel.add(heading);

        
        JLabel riddle = new JLabel("<html>A day of joy, a day of cheer,<br>" +
                "Comes twice a year, so bright and dear.<br>" +
                "With prayers at dawn and feasts so grand,<br>" +
                "A time to give with a helping hand.<br>" +
                "What am I?</html>", SwingConstants.CENTER);
        riddle.setBounds(50, 100, 500, 100); 
        riddle.setForeground(Color.WHITE);
        riddle.setFont(new Font("Georgia", Font.BOLD, 16)); 
        backgroundLabel.add(riddle);

        
        JTextField answerField = new JTextField();
        answerField.setBounds(213, 220, 200, 30); 
        backgroundLabel.add(answerField);

        
        JButton submitButton = new JButton("Submit");
        submitButton.setBounds(263, 270, 100, 40); 
        backgroundLabel.add(submitButton);

        submitButton.addActionListener(e -> {
            String answer = answerField.getText().trim().toLowerCase();
            if (answer.equals("eid")) {
                JOptionPane.showMessageDialog(this, "Correct! Proceeding to Round 3.");
                dispose();
                new Round3();
            } else {
                JOptionPane.showMessageDialog(this, "Wrong answer! Returning to main page.");
                dispose();
                new MainPage();
            }
        });

        setVisible(true);
    }
}


class Round3 extends JFrame {
    Round3() {
        setTitle("Round 3 - Quiz");
        setSize(626, 376);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        

        
        ImageIcon commonBackground = new ImageIcon("bg.jpg");
        JLabel backgroundLabel = new JLabel(commonBackground);
        backgroundLabel.setBounds(0, 0, 626, 376);
        add(backgroundLabel);

        JLabel quizLabel = new JLabel("Quick Quiz", SwingConstants.CENTER);
        quizLabel.setBounds(100, 30, 426, 50);
        quizLabel.setForeground(Color.YELLOW);
        quizLabel.setFont(new Font("Georgia", Font.BOLD, 30)); 
        backgroundLabel.add(quizLabel);

       
        JLabel question = new JLabel("What does 'Eid' actually mean?", SwingConstants.CENTER);
        question.setBounds(163, 100, 300, 30);
        question.setForeground(Color.WHITE);
        backgroundLabel.add(question);

        
        String[] options = {"Celebration", "Festival", "Happiness", "Feast"};
        int correctIndex = 2;

        
        for (int i = 0; i < options.length; i++) {
            JButton optionButton = new JButton(options[i]);
            optionButton.setBounds(163 + (i % 2) * 180, 150 + (i / 2) * 50, 120, 40);
            backgroundLabel.add(optionButton);

            
            int index = i;
            optionButton.addActionListener(e -> {
                if (index == correctIndex) {
                    JOptionPane.showMessageDialog(this, "Congratulations! You won!");
                    dispose();
                    new ClaimPage();
                } else {
                    JOptionPane.showMessageDialog(this, "Wrong answer! Better Luck Next Time.");
                    dispose();
                    new MainPage();
                }
            });
        }

        setVisible(true);
    }
}

class ClaimPage extends JFrame {
    ClaimPage() {
        setTitle("Congratulations!");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        ImageIcon commonBackground = new ImageIcon("eid.png");
        JLabel backgroundLabel = new JLabel(commonBackground);
        backgroundLabel.setBounds(0, 0, 400, 400);
        add(backgroundLabel);


        setVisible(true);
    }
} 