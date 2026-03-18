package com.example.vitavest.repository;

import com.example.vitavest.model.Goal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GoalRepository extends JpaRepository<Goal, Long> {
    List<Goal> findByUserIdOrderByIdDesc(Long userId);
}