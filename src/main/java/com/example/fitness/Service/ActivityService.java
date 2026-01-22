package com.example.fitness.Service;


import com.example.fitness.dto.ActivityRequest;
import com.example.fitness.entity.Activity;

public interface ActivityService{
    Activity logActivity(ActivityRequest request);
}
