/*
Isaiah Clark
Programming Exercise 7
8/19/2025
COP2551C Intro to OOP Java
Description:
This program is designed to allow a user to play
a game of guessing the number that is rolled on
a di and at the end of the 10th game tallies displays
the stats of the results of each game
*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

//programmingExercise7 class
public class programmingExercise7 extends JFrame {
    private JTextField guessField;
    private JButton rollButton;
    private JLabel diceImageLabel;
    private JLabel resultLabel;
    private JLabel statsLabel;

    private int attempts = 0;
    private int correctGuesses = 0;

    private int totalGames = 0;
    private int wins = 0;
    private int ties = 0;
    private int losses = 0;

    private Random random = new Random();
    
    //method programmingExercise7
    public programmingExercise7() {
        setTitle("Dice Guess Game");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // North panel: Input
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Enter your guess (1-6): "));
        guessField = new JTextField(5);
        inputPanel.add(guessField);
        rollButton = new JButton("Roll Dice");
        inputPanel.add(rollButton);
        add(inputPanel, BorderLayout.NORTH);

        // Center panel: Dice image
        diceImageLabel = new JLabel();
        diceImageLabel.setHorizontalAlignment(JLabel.CENTER);
        updateDiceImage(1); // default image
        add(diceImageLabel, BorderLayout.CENTER);

        // South panel: Result and Stats
        JPanel southPanel = new JPanel(new GridLayout(3, 1));
        resultLabel = new JLabel("Game started. Good luck!", SwingConstants.CENTER);
        statsLabel = new JLabel("Stats will be shown here after the game.", SwingConstants.CENTER);
        southPanel.add(resultLabel);
        southPanel.add(statsLabel);
        add(southPanel, BorderLayout.SOUTH);

        // Button Action
        rollButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                playTurn();
            }
        });

        setVisible(true);
        
    }//end method programmingExercise7

    //method playTurn
    private void playTurn() {
        String input = guessField.getText().trim();
        int guess;

        try {
            guess = Integer.parseInt(input);
            if (guess < 1 || guess > 6) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number between 1 and 6.");
            return;
        }

        int roll = random.nextInt(6) + 1;
        updateDiceImage(roll);

        if (guess == roll) {
            correctGuesses++;
            resultLabel.setText("Correct! Dice rolled: " + roll);
        } else {
            resultLabel.setText("Wrong! Dice rolled: " + roll);
        }

        attempts++;

        if (attempts == 10) {
            endGame();
        }

        guessField.setText("");
        guessField.requestFocus();
        
    }//end method playTurn
    
    //method endGame  
    private void endGame() {
        totalGames++;
        String outcome;
        if (correctGuesses > 5) {
            wins++;
            outcome = "You win!";
        } else if (correctGuesses == 5) {
            ties++;
            outcome = "It's a tie.";
        } else {
            losses++;
            outcome = "You lose.";
        }

        double winPercent = (wins * 100.0) / totalGames;
        double tiePercent = (ties * 100.0) / totalGames;
        double lossPercent = (losses * 100.0) / totalGames;

        statsLabel.setText("<html>Total Games: " + totalGames * 10 +
                "<br>Wins: " + wins + " (" + String.format("%.1f", winPercent) + "%)" +
                "<br>Ties: " + ties + " (" + String.format("%.1f", tiePercent) + "%)" +
                "<br>Losses: " + losses + " (" + String.format("%.1f", lossPercent) + "%)</html>");

        JOptionPane.showMessageDialog(this, "Game Over!\nCorrect guesses: " + correctGuesses +
                "\n" + outcome + "\n\nStart a new game.");

        // Reset for next game
        attempts = 0;
        correctGuesses = 0;
        resultLabel.setText("New game started. Good luck!");
        
    }//end method endGame
   
    private void updateDiceImage(int number) {
        ImageIcon icon = new ImageIcon("dice" + number + ".png");
        diceImageLabel.setIcon(icon);
    }
     
    //main class
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new programmingExercise7());
    }
}
