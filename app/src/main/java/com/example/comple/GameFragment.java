package com.example.comple;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;

import com.example.comple.game.WordLoader;
import com.example.comple.game.WordValidator;

public class GameFragment extends Fragment {

    private ArrayList<String> commonWords;
    private ArrayList<String> startingWords;

    private WordValidator validator;

    private String startingWord;
    private String currentWord;
    private String targetWord = "code";

    private int guessCount = 0;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_game, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        startGame();
    }

    private void startGame() {

        // Load both word lists
        commonWords = WordLoader.loadWords(requireContext(), "words.txt");

        startingWords = WordLoader.loadWords(requireContext(), "code_starts.txt");

        // Create the validator
        validator = new WordValidator(commonWords);

        // Make sure the files loaded correctly
        if (startingWords.isEmpty() || !validator.isValidWord(targetWord)) {
            return;
        }

        // Select a random starting word
        int randomIndex = (int)(Math.random() * startingWords.size());

        startingWord = startingWords.get(randomIndex);

        currentWord = startingWord;
        guessCount = 0;
    }
}
