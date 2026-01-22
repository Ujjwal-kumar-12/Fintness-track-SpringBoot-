package com.example.fitness.dto;

public class ActivityRequest {

    // ✅ FIELDS MUST EXIST
    private String activityType;
    private int durationMinutes;
    private double userWeightKg;

    public String getActivityType() {
        return activityType;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getUserWeightKg() {
        return userWeightKg;
    }

    public void setUserWeightKg(double userWeightKg) {
        this.userWeightKg = userWeightKg;
    }
}
