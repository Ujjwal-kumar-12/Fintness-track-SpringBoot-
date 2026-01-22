package com.example.fitness.Service;

import com.example.fitness.Repository.ActivityRepository;
import com.example.fitness.dto.ActivityRequest;
import com.example.fitness.entity.Activity;
import com.example.fitness.util.CalorieCalculator;
import org.springframework.stereotype.Service;

@Service
public class ActivityServiceImpl implements ActivityService {
    private final ActivityRepository repository;
    public ActivityServiceImpl(ActivityRepository repository){
        this.repository=repository;
    }
    @Override
    public Activity logActivity(ActivityRequest request) {
        double calories = CalorieCalculator.calculate(
                request.getActivityType(),
                request.getDurationMinutes(),
                request.getUserWeightKg()
        );
        Activity activity = new Activity();
        activity.setActivityType(request.getActivityType());
        activity.setDurationMinutes(request.getDurationMinutes());
        activity.setUserWeightKg(request.getUserWeightKg());
        activity.setCaloriesBurned(calories);
        return repository.save(activity);

    }
}
