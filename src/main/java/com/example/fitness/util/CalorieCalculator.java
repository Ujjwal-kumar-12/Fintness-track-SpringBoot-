package com.example.fitness.util;

public class CalorieCalculator {
    public static double calculate(String activityType, int minutes,
                                   double weightKg){
        double met;
        switch (activityType.toUpperCase()){
            case "WALKING" -> met=3.5;
            case "RUNNING" -> met=7.0;
            default -> throw new IllegalArgumentException("Invalid activity");

        }
        return met*weightKg*minutes/60;
    }
}
