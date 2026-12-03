package com.example.comple.game;

import android.content.Context;
import java.util.ArrayList;
import java.util.Scanner;

public class WordLoader {

    public static ArrayList<String> loadWords(
            Context context, String fileName) {

        ArrayList<String> words = new ArrayList<>();

        try {Scanner scanner = new Scanner(context.getAssets().open(fileName));

            while (scanner.hasNext()) {
                String word = scanner.next();
                words.add(word.toLowerCase());
            }

            scanner.close();

        } catch (Exception e) {
            // File could not be loaded
        }

        return words;
    }
}
