package com.example.comple;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.comple.databinding.FragmentResultsBinding;

public class ResultsFragment extends Fragment {

    private FragmentResultsBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentResultsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        // Get the completed game's information
        Bundle results = getArguments();

        if (results != null) {

            String startingWord = results.getString("startingWord", "");

            String targetWord = results.getString("targetWord", "");

            int guessCount = results.getInt("guessCount", 0);
            int minimumMoves = results.getInt("minimumMoves", -1);

            // Display the results
            binding.resultStartWordText.setText(startingWord);
            binding.resultTargetWordText.setText(targetWord);
            binding.resultMovesText.setText(String.valueOf(guessCount));


            if (minimumMoves >= 0) {
                binding.bestMovesText.setText(String.valueOf(minimumMoves));
            } else {
                binding.bestMovesText.setText("N/A");
            }


        }


        // Play another game

        binding.playAgainButton.setOnClickListener(v -> {

            Bundle args = new Bundle();

            if (getArguments() != null) {
                args.putString("previousWord", getArguments().getString("startingWord"));
            }

            args.putBoolean("newGame", true);

            NavController navController = NavHostFragment.findNavController(this);

            navController.navigate(R.id.action_resultsFragment_to_gameFragment, args);
        });

        // view stats after game
        binding.fullStatisticsButton.setOnClickListener(v -> {
            NavController navController = NavHostFragment.findNavController(this);

            navController.navigate(R.id.action_resultsFragment_to_statisticsFragment);
        });


        // Return to Main Menu
        binding.resultsMainMenuButton.setOnClickListener(v -> {
            NavController navController = NavHostFragment.findNavController(this);

            navController.navigate(R.id.action_resultsFragment_to_mainMenuFragment);
        });
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}