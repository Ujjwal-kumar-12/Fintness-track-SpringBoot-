package com.example.fitness.Controller;

import com.example.fitness.Service.ActivityService;
import com.example.fitness.dto.ActivityRequest;
import com.example.fitness.entity.Activity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/activities")
public class ActivityController {
    private final ActivityService service;
    public ActivityController(ActivityService service){
        this.service=service;
    }
    @PostMapping
    public Activity logActivity(@RequestBody ActivityRequest request){
        return service.logActivity(request);
    }
}
