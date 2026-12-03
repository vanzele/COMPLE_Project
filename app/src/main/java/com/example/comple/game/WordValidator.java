
package com.example.comple.game;

import java.util.ArrayList;

public class WordValidator {

    private ArrayList<String> validWords;

    public WordValidator(ArrayList<String> words) {
        validWords = words;
    }

    // Check if the word exists in our dictionary
    public boolean isValidWord(String word) {
        word = word.toLowerCase();

        return validWords.contains(word);
    }

    // Check if exactly one letter changed
    public boolean isOneLetterDifferent(
            String currentWord, String newWord) {

        if (currentWord.length() != 4 || newWord.length() != 4) {
            return false;
        }

        int differences = 0;

        for (int i = 0; i < 4; i++) {
            if (currentWord.charAt(i) != newWord.charAt(i)) {
                differences++;
            }
        }

        return differences == 1;
    }

    // Check if the player's guess is allowed
    public boolean isValidMove(String currentWord, String newWord) {

        newWord = newWord.toLowerCase();
        currentWord = currentWord.toLowerCase();

        if (!isValidWord(newWord)) {
            return false;
        }

        if (!isOneLetterDifferent(currentWord, newWord)) {
            return false;
        }

        return true;
    }
}
