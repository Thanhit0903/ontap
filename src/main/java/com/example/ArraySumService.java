package com.example;

public class ArraySumService {
    public int sumArray(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        for (int number : numbers) {
            if (number < 0 || number > 1000) {
                throw new IllegalArgumentException("Array elements must be between 0 and 1000");
            }
        }
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }
}
