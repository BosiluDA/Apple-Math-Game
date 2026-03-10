package com.apple.game.engine;

import java.awt.image.BufferedImage;

public class GameEngine {
    private String thePlayer = null;
    private int score = 0;
    private GameServer theGames = new GameServer();
    private Game current = null;
    private int questionsAnswered = 0;

    public GameEngine(String player) {
        this.thePlayer = player;
    }

    public BufferedImage nextGame() {
        current = theGames.getRandomGame();
        questionsAnswered++;
        return current.getImage();
    }

    public boolean checkSolution(int i) {
        if (current != null && i == current.getSolution()) {
            score++;
            return true;
        }
        return false;
    }

    public int getScore() {
        return score;
    }

    public String getCurrentMathFact() {
        if (current != null) {
            return current.getMathFact();
        }
        return "Welcome to Apple Math Game!";
    }

    public String getCurrentQuestion() {
        if (current != null) {
            return current.getQuestion();
        }
        return "🍎 + 🍎 = ?";
    }

    public int getQuestionsAnswered() {
        return questionsAnswered;
    }

    public String getPlayer() {
        return thePlayer;
    }
}