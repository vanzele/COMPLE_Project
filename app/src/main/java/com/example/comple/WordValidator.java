
package com.example.comple;

import java.util.Set;
import java.util.Locale;

public class WordValidator {

    // Checks if the word contains exactly four letters
    public static boolean isFourLetterWord(String word) {
        return word != null && word.matches("[a-zA-Z]{4}");
    }

    // Checks if the word exists in the dictionary (case-insensitive)
    public static boolean isValidWord(String word, Set<String> dictionary) {

        if (!isFourLetterWord(word) || dictionary == null) {
            return false;
        }

        for (String validWord : dictionary) {
            if (word.equalsIgnoreCase(validWord)) {
                return true;
            }
        }

        return false;
    }

    // Checks if exactly one letter has changed (case-insensitive)
    public static boolean isOneLetterDifferent(String currentWord, String previousWord) {

        if (!isFourLetterWord(currentWord) || !isFourLetterWord(previousWord)) {
            return false;
        }

        int differences = 0;

        for (int i = 0; i < 4; i++) {
            if (Character.toUpperCase(currentWord.charAt(i))
                    != Character.toUpperCase(previousWord.charAt(i))) {
                differences++;
            }
        }

        return differences == 1;
    }
}
