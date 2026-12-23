package com.example.expensetracker;

public class TestTransaction {

    public static void main(String args[])
    {
        Transaction t1 = new Transaction(
                1,
                "Lunch",
                500.0,
                "Food",
                "Expense",
                "22-12-2026"
        );

        System.out.println(t1.getTitle());
        System.out.println(t1.getAmount());
    }
}
