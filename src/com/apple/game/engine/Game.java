package com.apple.game.engine;

import java.awt.image.BufferedImage;

public class Game {
    private BufferedImage image = null;
    private int solution = -1;
    private String mathFact = "";
    private String question = "";

    public Game(BufferedImage image, int solution) {
        this.image = image;
        this.solution = solution;
        this.mathFact = "Welcome to Apple Math Game!";
        this.question = "🍎 + 🍎 = ?";
    }

    public Game(BufferedImage image, int solution, String mathFact) {
        this.image = image;
        this.solution = solution;
        this.mathFact = mathFact;
        this.question = "🍎 + 🍎 = ?";
    }

    // Constructor for text-based games
    public Game(BufferedImage image, int solution, String question, String mathFact) {
        this.image = image;
        this.solution = solution;
        this.question = question;
        this.mathFact = mathFact;
    }

    public BufferedImage getImage() {
        return image;
    }

    public int getSolution() {
        return solution;
    }

    public String getMathFact() {
        return mathFact;
    }

    public String getQuestion() {
        return question;
    }

    public void setMathFact(String mathFact) {
        this.mathFact = mathFact;
    }

    public void setQuestion(String question) {
        this.question = question;
    }
}