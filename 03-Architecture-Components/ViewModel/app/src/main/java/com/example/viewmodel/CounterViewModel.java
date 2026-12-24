package com.example.viewmodel;

import androidx.lifecycle.ViewModel;

public class CounterViewModel extends ViewModel {

    private int count = 0;

    public int getCount() {
        return count;
    }

    public void increment() {
        count++;
    }

    public void decrement() {
        count--;
    }

    public void reset() {
        count = 0;
    }
}
