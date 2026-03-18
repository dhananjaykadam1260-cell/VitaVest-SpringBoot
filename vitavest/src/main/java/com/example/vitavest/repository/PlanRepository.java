package com.example.vitavest.repository;

import com.example.vitavest.model.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlanRepository extends JpaRepository<Plan, Integer> {
    List<Plan> findAllByOrderByPriceAsc();
}