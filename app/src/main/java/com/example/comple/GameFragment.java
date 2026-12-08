
package com.example.comple;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Scanner;
import android.util.Log;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;


import com.example.comple.databinding.FragmentGameBinding;

import androidx.navigation.NavController;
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
    private int minimumMoves = -1;
    private boolean gameFinished = false;
    private String wordHistory = "";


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
        startGame(savedInstanceState != null);

        // keyboard fix
        binding.wordInput.setOnEditorActionListener((v, actionId, event) -> {

            if (actionId == EditorInfo.IME_ACTION_DONE && event == null) {

                String input = binding.wordInput.getText().toString().trim();

                // Ignore empty submissions.
                if (!input.isEmpty()) {
                    submitGuess();
                }

                return true;
            }

            return false;
        });

        // Return to the main menu without ending the current puzzle.
        binding.gameMainMenuButton.setOnClickListener(v -> {
            NavController navController = NavHostFragment.findNavController(this);

            if (!navController.popBackStack(R.id.mainMenuFragment, false)) {
                navController.navigate(R.id.mainMenuFragment);
            }
        });

        // Allow submission using the Submit button.
        binding.submitWordButton.setOnClickListener(v -> submitGuess());
    }

    // Load four-letter words from a local text file.
    @NonNull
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
    private void startGame(boolean isRecreation) {

        // Load the acceptable words and possible starting words.
        dictionary = new HashSet<>(loadWords("words.txt"));
        startingWords = loadWords("code_starts.txt");

        // Remove invalid starting words.
        startingWords.removeIf(word -> !dictionary.contains(word) || word.equals(targetWord));

        // Stop if the required files or words are missing.
        if (!dictionary.contains(targetWord) || startingWords.isEmpty()) {
            showMessage(R.string.word_list_load_error);
            binding.submitWordButton.setEnabled(false);
            return;
        }


        // Check whether the player requested a new puzzle
        boolean newGame = getArguments() != null && getArguments().getBoolean("newGame", false);

        if (newGame && !isRecreation) {
            clearProgress();
        } else if (loadProgress()) {
            return;
        }

        // Randomly choose a starting word.
        String previousWord = "";

        if (getArguments() != null) {
            previousWord = getArguments().getString("previousWord", "");
        }

        if (startingWords.size() > 1) {
            startingWords.remove(previousWord);
        }

        int randomIndex = random.nextInt(startingWords.size());
        startingWord = startingWords.get(randomIndex);

        currentWord = startingWord;
        guessCount = 0;
        wordHistory = "";
        minimumMoves = getMinimumMoves(startingWord);
        gameFinished = false;

        // Display the starting and target words.
        binding.startWordText.setText(startingWord);
        binding.targetWordText.setText(targetWord);

        // Clear the previous word ladder.
        binding.wordLadderContainer.removeAllViews();

        addWordToHistory(startingWord);

        binding.wordInput.setText("");
        binding.submitWordButton.setEnabled(true);

        updateGuessCount();

        saveProgress();
    }

    // Validate the player's submitted word.
    private void submitGuess() {


        if (gameFinished || currentWord == null) {
            return;
        }

        String newWord = binding.wordInput.getText()
                .toString()
                .trim()
                .toUpperCase(Locale.ROOT);

        // check the input contains exactly four letters.
        if (!WordValidator.isFourLetterWord(newWord)) {
            showMessage(R.string.invalid_four_letter_word);
            return;
        }

        // prevent submitting the current word again.
        if (newWord.equalsIgnoreCase(currentWord)) {
            showMessage(R.string.duplicate_word);
            return;
        }

        // check the word exists in the dictionary.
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
        wordHistory += newWord + ",";

        updateGuessCount();
        addWordToHistory(newWord);

        binding.wordInput.setText("");

        saveProgress();

        // Check whether the player reached the target.

        if (currentWord.equals(targetWord)) {

            gameFinished = true;
            binding.submitWordButton.setEnabled(false);
            saveGameStats();
            clearProgress();

            Bundle results = new Bundle();

            results.putString("startingWord", startingWord);
            results.putString("targetWord", targetWord);
            results.putInt("guessCount", guessCount);
            results.putInt("minimumMoves", minimumMoves);


            NavHostFragment.findNavController(this).navigate(R.id.action_gameFragment_to_resultsFragment, results);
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

        binding.wordLadderScrollView.post(() ->
                binding.wordLadderScrollView.fullScroll(View.FOCUS_DOWN)
        );
    }

    // Display a short message to the player.
    private void showMessage(int messageId) {
        Toast.makeText(
                requireContext(),
                messageId,
                Toast.LENGTH_SHORT
        ).show();
    }

    // Get the minimum required moves for the starting word
    private int getMinimumMoves(String startingWord) {

        try {
            Scanner scanner = new Scanner(requireContext().getAssets().open("code_min_moves.txt"));

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");

                if (parts.length == 2 && parts[0].trim().equalsIgnoreCase(startingWord)) {

                    int moves = Integer.parseInt(parts[1].trim());
                    scanner.close();
                    return moves;
                }
            }

            scanner.close();

        } catch (Exception e) {
            Log.e("GameFragment", "Could not load minimum moves", e);
        }

        return -1;
    }

    //Save the Game stats of the player
    private void saveGameStats() {

        SharedPreferences prefs = requireContext().getSharedPreferences("GameStats", 0);

        int gamesWon = prefs.getInt("gamesWon", 0);
        int totalMoves = prefs.getInt("totalMoves", 0);
        int bestMoves = prefs.getInt("bestMoves", 0);

        gamesWon++;
        totalMoves += guessCount;

        if (bestMoves == 0 || guessCount < bestMoves) {
            bestMoves = guessCount;
        }

        SharedPreferences.Editor editor = prefs.edit();

        editor.putInt("gamesWon", gamesWon);
        editor.putInt("totalMoves", totalMoves);
        editor.putInt("bestMoves", bestMoves);


        // Load perfect game and streak statistics.
        int perfectGames = prefs.getInt("perfectGames", 0);
        int currentStreak = prefs.getInt("currentStreak", 0);
        int bestStreak = prefs.getInt("bestStreak", 0);

        // Check whether the player completed the puzzle in minimum moves.
        if (minimumMoves >= 0 && guessCount == minimumMoves) {

            perfectGames++;
            currentStreak++;

            // Save the highest streak achieved.
            if (currentStreak > bestStreak) {
                bestStreak = currentStreak;
            }

        } else {

            // Completing a puzzle with extra moves breaks the streak.
            currentStreak = 0;
        }

// Save the updated statistics.
        editor.putInt("perfectGames", perfectGames);
        editor.putInt("currentStreak", currentStreak);
        editor.putInt("bestStreak", bestStreak);


        editor.apply();
    }

    // Saves game progress for when the app is reopened
    private void saveProgress() {

        SharedPreferences prefs = requireContext().getSharedPreferences("GameProgress", 0);

        SharedPreferences.Editor editor = prefs.edit();

        editor.putString("startingWord", startingWord);
        editor.putString("currentWord", currentWord);
        editor.putInt("guessCount", guessCount);
        editor.putString("wordHistory", wordHistory);

        editor.apply();
    }

    // Loads game progress when the app is reopened
    private boolean loadProgress() {

        SharedPreferences prefs = requireContext().getSharedPreferences("GameProgress", 0);

        if (!prefs.contains("startingWord")) {
            return false;
        }

        startingWord = prefs.getString("startingWord", "");
        currentWord = prefs.getString("currentWord", "");
        guessCount = prefs.getInt("guessCount", 0);
        wordHistory = prefs.getString("wordHistory", "");

        // Check that the saved puzzle is still valid
        if (!startingWords.contains(startingWord) || !dictionary.contains(currentWord)) {
            clearProgress();
            return false;
        }

        // Restore the puzzle information
        binding.startWordText.setText(startingWord);
        binding.targetWordText.setText(targetWord);

        binding.wordLadderContainer.removeAllViews();

        addWordToHistory(startingWord);

        if (!wordHistory.isEmpty()) {
            String[] words = wordHistory.split(",");

            for (String word : words) {
                addWordToHistory(word);
            }
        }

        updateGuessCount();
        binding.wordInput.setText("");
        binding.submitWordButton.setEnabled(true);
        gameFinished = false;

        minimumMoves = getMinimumMoves(startingWord);

        return true;
    }

    // Clears game progress after each game
    private void clearProgress() {

        SharedPreferences prefs = requireContext().getSharedPreferences("GameProgress", 0);

        prefs.edit().clear().apply();
    }






    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
