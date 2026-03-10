package com.apple.game.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameServer {

    private List<TextGame> gameLibrary = new ArrayList<>();
    private Random random = new Random();

    public GameServer() {
        // Create text-based math puzzles with apple emojis
        initializeGames();
    }

    private void initializeGames() {
        // Format: question, answer, fun fact
        gameLibrary.add(new TextGame("🍎 + 🍎 = ?", 2,
                "Did you know? Apples float because they're 25% air!"));

        gameLibrary.add(new TextGame("🍎🍎 + 🍎 = ?", 3,
                "Math fact: Zero is the only number that can't be written in Roman numerals."));

        gameLibrary.add(new TextGame("🍎🍎🍎 - 🍎 = ?", 2,
                "Apple fact: It takes about 36 apples to make one gallon of apple cider."));

        gameLibrary.add(new TextGame("🍎 × 3 = ?", 3,
                "Math fact: The equals sign (=) was invented in 1557 by Robert Recorde."));

        gameLibrary.add(new TextGame("🍎🍎 + 🍎🍎 = ?", 4,
                "Apple fact: There are over 7,500 varieties of apples grown worldwide."));

        gameLibrary.add(new TextGame("10 ÷ 🍎 = 5<br>🍎 = ?", 2,
                "Math fact: A 'googol' is 1 followed by 100 zeros."));

        gameLibrary.add(new TextGame("🍎 × 🍎 = 9<br>🍎 = ?", 3,
                "Apple fact: Apple trees can live for over 100 years."));

        gameLibrary.add(new TextGame("🍎🍎🍎 + 🍎 = ?", 4,
                "Math fact: The number Pi (3.14) has been calculated to over 31 trillion digits."));

        gameLibrary.add(new TextGame("15 - 🍎🍎 = 13<br>🍎 = ?", 1,
                "Apple fact: Apples are a member of the rose family."));

        gameLibrary.add(new TextGame("🍎 × 5 = 10<br>🍎 = ?", 2,
                "Math fact: The word 'mathematics' comes from the Greek word 'mathema' meaning knowledge."));

        gameLibrary.add(new TextGame("🍎🍎 + 🍎🍎 + 🍎 = ?", 5,
                "Apple fact: The largest apple ever recorded weighed 4 pounds!"));

        gameLibrary.add(new TextGame("20 ÷ 🍎 = 4<br>🍎 = ?", 5,
                "Math fact: 111,111,111 × 111,111,111 = 12,345,678,987,654,321"));

        gameLibrary.add(new TextGame("🍎² = 9<br>🍎 = ?", 3,
                "Apple fact: Apple seeds contain cyanide, but you'd need to eat hundreds to get sick."));

        gameLibrary.add(new TextGame("🍎 + 🍎 + 🍎 = ?", 3,
                "Math fact: The number 0 was invented in India around the 5th century."));

        gameLibrary.add(new TextGame("🍎🍎🍎 - 🍎🍎 = ?", 1,
                "Apple fact: Apples float because they are 25% air!"));

        gameLibrary.add(new TextGame("8 ÷ 🍎 = 4<br>🍎 = ?", 2,
                "Math fact: A 'jiffy' is an actual unit of time - 1/100th of a second."));

        gameLibrary.add(new TextGame("🍎 × 7 = 14<br>🍎 = ?", 2,
                "Apple fact: The science of apple growing is called 'pomology'."));

        gameLibrary.add(new TextGame("🍎🍎 × 2 = ?", 4,
                "Math fact: The symbol for pi (π) has been used for over 250 years."));
    }

    public Game getRandomGame() {
        int index = random.nextInt(gameLibrary.size());
        TextGame selected = gameLibrary.get(index);

        // Create a game with text instead of image
        return new Game(null, selected.answer, selected.question, selected.funFact);
    }

    // Inner class for text-based games
    private class TextGame {
        String question;
        int answer;
        String funFact;

        TextGame(String question, int answer, String funFact) {
            this.question = question;
            this.answer = answer;
            this.funFact = funFact;
        }
    }
}