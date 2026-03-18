package com.example.vitavest.service;

import com.example.vitavest.model.Plan;
import com.example.vitavest.repository.PlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminPlanService {

    @Autowired
    private PlanRepository planRepository;

    public List<Plan> getAllPlans() {
        return planRepository.findAll();
    }

    public void deletePlan(Integer id) {
        planRepository.deleteById(id);
    }
    
    public void addPlan(Plan plan) {
        planRepository.save(plan);
    }
    
}