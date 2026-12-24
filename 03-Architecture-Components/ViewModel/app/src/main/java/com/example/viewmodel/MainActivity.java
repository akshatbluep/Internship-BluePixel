
package com.example.viewmodel;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.viewmodel.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private CounterViewModel counterViewModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize ViewBinding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        //Initialize ViewModel
        counterViewModel = new ViewModelProvider(this).get(CounterViewModel.class);

        //Display Initial counter value
        updateCounter();

        //Increment
        binding.btnIncrement.setOnClickListener(v -> {
            counterViewModel.increment();
            updateCounter();
        });

        //Decrement
        binding.btnDecrement.setOnClickListener(v -> {
            counterViewModel.decrement();
            updateCounter();
        });

        // Reset
        binding.btnReset.setOnClickListener(v ->{
            counterViewModel.reset();
            updateCounter();
        });
    }

    private void updateCounter(){
        binding.tvCount.setText(
                String.valueOf(counterViewModel.getCount())
        );
    }
}
