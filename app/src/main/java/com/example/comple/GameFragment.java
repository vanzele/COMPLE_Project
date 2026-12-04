
package com.example.comple;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.comple.databinding.FragmentGameBinding;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import java.util.Random;
import java.util.Set;

public class GameFragment extends Fragment {

    private FragmentGameBinding binding;

    private String startingWord;
    private String currentWord;
    private final String targetWord = "CODE";

    private int guessCount = 0;

    private Set<String> dictionary = new HashSet<>();
    private ArrayList<String> startingWords = new ArrayList<>();

    private final Random random = new Random();

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentGameBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Load the dictionary and begin a random puzzle.
        startGame();

        // Allow submission using the keyboard Done button.
        binding.wordInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                submitGuess();
                return true;
            }
            return false;
        });

        // Allow submission using the Submit button.
        binding.submitWordButton.setOnClickListener(v -> submitGuess());
    }

    // Load four-letter words from a local text file.
    private ArrayList<String> loadWords(String fileName) {

        ArrayList<String> words = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        requireContext().getAssets().open(fileName)))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String word = line.trim().toUpperCase(Locale.ROOT);

                if (WordValidator.isFourLetterWord(word)) {
                    words.add(word);
                }
            }

        } catch (IOException e) {
            showMessage(R.string.word_list_load_error);
        }

        return words;
    }

    // Initialize a new Easy difficulty puzzle.
    private void startGame() {

        // Load the acceptable words and possible starting words.
        dictionary = new HashSet<>(loadWords("words.txt"));
        startingWords = loadWords("code_starts.txt");

        // Remove invalid starting words.
        startingWords.removeIf(word ->
                !dictionary.contains(word) || word.equals(targetWord));

        // Stop if the required files or words are missing.
        if (!dictionary.contains(targetWord) || startingWords.isEmpty()) {
            showMessage(R.string.word_list_load_error);
            binding.submitWordButton.setEnabled(false);
            return;
        }

        // Randomly choose a starting word.
        int randomIndex = random.nextInt(startingWords.size());

        startingWord = startingWords.get(randomIndex);
        currentWord = startingWord;
        guessCount = 0;

        // Display the starting and target words.
        binding.startWordText.setText(startingWord);
        binding.targetWordText.setText(targetWord);
        binding.gameWordPlaceholder.setText(startingWord);

        // Clear previous gameplay information.
        binding.wordLadderContainer.removeAllViews();
        binding.wordInput.setText("");
        binding.submitWordButton.setEnabled(true);

        updateGuessCount();
    }

    // Validate the player's submitted word.
    private void submitGuess() {

        String newWord = binding.wordInput.getText()
                .toString()
                .trim()
                .toUpperCase(Locale.ROOT);

        // Check that the input contains exactly four letters.
        if (!WordValidator.isFourLetterWord(newWord)) {
            showMessage(R.string.invalid_four_letter_word);
            return;
        }

        // Check that the word exists in the dictionary.
        if (!WordValidator.isValidWord(newWord, dictionary)) {
            showMessage(R.string.invalid_dictionary_word);
            return;
        }

        // Check that exactly one letter changed.
        if (!WordValidator.isOneLetterDifferent(currentWord, newWord)) {
            showMessage(R.string.invalid_one_letter);
            return;
        }

        // Accept the guess.
        currentWord = newWord;
        guessCount++;

        updateGuessCount();
        addWordToHistory(newWord);

        binding.wordInput.setText("");

        // Check whether the player reached the target.
        if (currentWord.equals(targetWord)) {
            showMessage(R.string.game_complete);
            binding.submitWordButton.setEnabled(false);
        }
    }

    // Update the number of valid guesses.
    private void updateGuessCount() {
        binding.gameMoves.setText(
                getString(R.string.game_moves_format, guessCount)
        );
    }

    // Display an accepted word in the word ladder.
    private void addWordToHistory(String word) {

        TextView wordView = new TextView(requireContext());

        wordView.setText(word);
        wordView.setTextSize(24);
        wordView.setGravity(android.view.Gravity.CENTER);
        wordView.setPadding(8, 12, 8, 12);

        binding.wordLadderContainer.addView(wordView);
    }

    // Display a short message to the player.
    private void showMessage(int messageId) {
        Toast.makeText(
                requireContext(),
                messageId,
                Toast.LENGTH_SHORT
        ).show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
