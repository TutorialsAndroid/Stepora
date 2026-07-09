package com.heatic.stepora.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.heatic.stepora.databinding.FragmentHomeBinding;
import com.heatic.stepora.sensor.StepCounterListener;
import com.heatic.stepora.sensor.StepCounterManager;

public class HomeFragment extends Fragment implements StepCounterListener {

    private FragmentHomeBinding binding;

    private StepCounterManager stepCounterManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentHomeBinding.inflate(inflater, container, false);

        initUI();

        stepCounterManager =
                new StepCounterManager(requireContext(), this);

        return binding.getRoot();
    }

    private void initUI() {

        binding.tvSteps.setText("0");
        binding.tvDistance.setText("0.00 km");
        binding.tvCalories.setText("0 kcal");
        binding.tvWalkingTime.setText("0 min");

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void onResume() {
        super.onResume();
        stepCounterManager.start();
    }

    @Override
    public void onPause() {
        super.onPause();
        stepCounterManager.stop();
    }

    @Override
    public void onStepChanged(int todaySteps) {

        binding.tvSteps.setText(String.valueOf(todaySteps));

        float distance = todaySteps * 0.00075f;

        binding.tvDistance.setText(
                String.format("%.2f km", distance));

        int calories = (int) (todaySteps * 0.04f);

        binding.tvCalories.setText(calories + " kcal");

        int walkingMinutes = todaySteps / 100;

        binding.tvWalkingTime.setText(
                walkingMinutes + " min");

        int progress = Math.min(todaySteps / 100, 100);

        binding.progressGoal.setProgress(progress);

    }
}