package com.example.vitavest.service;

import com.example.vitavest.model.Plan;
import com.example.vitavest.repository.PlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanService {

    @Autowired
    private PlanRepository planRepository;

    public List<Plan> getAllPlansOrderedByPrice() {
        return planRepository.findAllByOrderByPriceAsc();
    }
}