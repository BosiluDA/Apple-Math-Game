package com.apple.game.peripherals;

import com.apple.game.engine.GameEngine;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;

public class GameGUI extends JFrame implements ActionListener, KeyListener {

    private static final long serialVersionUID = -107785653906635L;

    private GameEngine myGame = null;
    private BufferedImage currentGame = null;
    private JTextArea infoArea = null;
    private JTextArea factArea = null;
    private JLabel questionLabel = null;
    private JLabel timerLabel = null;
    private Timer questionTimer = null;
    private int timeLeft = 15; // 15 seconds per question

    @Override
    public void actionPerformed(ActionEvent e) {
        if (questionTimer != null) {
            questionTimer.stop();
        }

        int solution = Integer.parseInt(e.getActionCommand());
        boolean correct = myGame.checkSolution(solution);
        int score = myGame.getScore();

        if (correct) {
            JOptionPane.showMessageDialog(GameGUI.this, "✅ Correct! Well done!");
            loadNextQuestion();
        } else {
            infoArea.setText("❌ Incorrect! Try again! Score: " + score);
            // Reset timer
            timeLeft = 15;
            timerLabel.setText("⏱️ Time: 15s");
            questionTimer.restart();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();

        if (keyCode >= KeyEvent.VK_0 && keyCode <= KeyEvent.VK_9) {
            int num = keyCode - KeyEvent.VK_0;
            // Simulate button click
            actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, String.valueOf(num)));
        } else if (keyCode == KeyEvent.VK_ENTER) {
            infoArea.setText("Press a number key to answer!");
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    private void loadNextQuestion() {
        currentGame = myGame.nextGame(); // Not used but kept for compatibility

        // Update question
        String question = myGame.getCurrentQuestion();
        questionLabel.setText("<html><center>" + question + "</center></html>");

        // Update score and fact
        infoArea.setText("🍎 Score: " + myGame.getScore() + " | Questions: " + myGame.getQuestionsAnswered());
        factArea.setText("🍎 Fun Fact: " + myGame.getCurrentMathFact());

        // Reset timer
        timeLeft = 15;
        timerLabel.setText("⏱️ Time: 15s");
        if (questionTimer != null) {
            questionTimer.restart();
        }
    }

    private void initGame(String player) {
        setSize(700, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("🍎 Apple Math Challenge - Player: " + (player != null ? player : "Guest"));

        // Add key listener
        addKeyListener(this);
        setFocusable(true);
        requestFocusInWindow();

        JPanel panel = new JPanel();
        panel.setLayout(null); // Absolute positioning
        panel.setBackground(new Color(255, 255, 230)); // Light yellow background

        myGame = new GameEngine(player);
        currentGame = myGame.nextGame();

        // Timer label
        timerLabel = new JLabel("⏱️ Time: 15s");
        timerLabel.setBounds(300, 10, 150, 30);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(timerLabel);

        // Info area (score)
        infoArea = new JTextArea();
        infoArea.setBounds(50, 40, 400, 40);
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Arial", Font.BOLD, 14));
        infoArea.setText("🍎 Score: 0 | Questions: 0");
        infoArea.setBackground(new Color(255, 255, 230));
        panel.add(infoArea);

        // Question display (with emojis and bold text)
        questionLabel = new JLabel();
        questionLabel.setBounds(100, 100, 500, 200);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 48));
        questionLabel.setHorizontalAlignment(JLabel.CENTER);
        questionLabel.setVerticalAlignment(JLabel.CENTER);
        questionLabel.setBackground(new Color(255, 200, 200));
        questionLabel.setOpaque(true);
        questionLabel.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
        String question = myGame.getCurrentQuestion();
        questionLabel.setText("<html><center>" + question + "</center></html>");
        panel.add(questionLabel);

        // Fact area
        factArea = new JTextArea();
        factArea.setBounds(50, 320, 600, 60);
        factArea.setEditable(false);
        factArea.setLineWrap(true);
        factArea.setWrapStyleWord(true);
        factArea.setFont(new Font("Arial", Font.ITALIC, 14));
        factArea.setText("🍎 Fun Fact: " + myGame.getCurrentMathFact());
        factArea.setBackground(new Color(255, 255, 200));
        factArea.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 2));
        panel.add(factArea);

        // Buttons 0-9
        int x = 100;
        int y = 420;
        for (int i = 0; i < 11; i++) {
            JButton btn = new JButton(String.valueOf(i));
            btn.setBounds(x + (i * 45), y, 70, 60);
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.setBackground(new Color(200, 255, 200));
            panel.add(btn);
            btn.addActionListener(this);
        }

        // Instructions
        JLabel instLabel = new JLabel("⌨️ Press number keys or click buttons to answer");
        instLabel.setBounds(150, 480, 400, 30);
        instLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(instLabel);



        getContentPane().add(panel);

        // Set up timer
        setupTimer();
    }

    private void setupTimer() {
        questionTimer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timeLeft--;
                timerLabel.setText("⏱️ Time: " + timeLeft + "s");

                if (timeLeft <= 0) {
                    questionTimer.stop();
                    JOptionPane.showMessageDialog(GameGUI.this, "⏰ Time's up! Moving to next question.");
                    loadNextQuestion();
                }

                // Change color when time is low
                if (timeLeft <= 5) {
                    timerLabel.setForeground(Color.RED);
                } else {
                    timerLabel.setForeground(Color.BLACK);
                }
            }
        });
        questionTimer.setInitialDelay(0);
        questionTimer.start();
    }

    public GameGUI() {
        super();
        initGame("Guest");
    }

    public GameGUI(String player) {
        super();
        initGame(player);
    }

    public static void main(String[] args) {
        // Start with login screen
        LoginGUI.main(args);
    }
}