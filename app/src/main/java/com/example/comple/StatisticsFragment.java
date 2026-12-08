package com.example.comple;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import android.content.SharedPreferences;
import java.util.Locale;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.comple.databinding.FragmentStatisticsBinding;

public class StatisticsFragment extends Fragment {

    private FragmentStatisticsBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentStatisticsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);
        loadStats();

        // return to the main menu
        binding.statisticsMainMenuButton.setOnClickListener(v -> {
            NavController navController = NavHostFragment.findNavController(this);
            navController.navigate(R.id.action_statisticsFragment_to_mainMenuFragment);
        });
    }


    private void loadStats() {

        SharedPreferences prefs = requireContext().getSharedPreferences("GameStats", 0);

        int gamesWon = prefs.getInt("gamesWon", 0);
        int totalMoves = prefs.getInt("totalMoves", 0);
        int bestMoves = prefs.getInt("bestMoves", 0);
        int perfectGames = prefs.getInt("perfectGames", 0);

        // Display completed games and wins
        binding.gamesPlayedText.setText(String.valueOf(gamesWon));

        binding.gamesWonText.setText(String.valueOf(gamesWon));

        binding.winRateText.setText(String.valueOf(perfectGames));

        // Calculate average moves
        double averageMoves = 0;

        if (gamesWon > 0) {
            averageMoves = (double) totalMoves / gamesWon;
        }

        binding.averageMovesText.setText(String.format(Locale.US, "%.1f", averageMoves));

        // Display the player's highest consecutive perfect-game streak.
        int bestStreak = prefs.getInt("bestStreak", 0);

        binding.bestStreakText.setText(String.valueOf(bestStreak));
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}