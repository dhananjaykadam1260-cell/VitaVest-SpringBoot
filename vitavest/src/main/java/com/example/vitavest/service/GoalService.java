package com.example.vitavest.service;

import com.example.vitavest.model.Goal;
import com.example.vitavest.model.User;
import com.example.vitavest.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GoalService {

    @Autowired
    private GoalRepository goalRepository;

    public List<Goal> getUserGoals(Long userId) {
        return goalRepository.findByUserIdOrderByIdDesc(userId);
    }

    public void addGoal(User user, String goalName, int targetValue) {
        Goal goal = new Goal();
        goal.setUser(user);
        goal.setGoalName(goalName);
        goal.setTargetValue(targetValue);
        goal.setCurrentValue(0);
        goal.setCompleted(0);
        goalRepository.save(goal);
    }

    public void completeGoal(Long goalId, Long userId) {
        goalRepository.findById(goalId).ifPresent(goal -> {
            if (goal.getUser().getId().equals(userId)) {
                goal.setCompleted(1);
                goalRepository.save(goal);
            }
        });
    }
}