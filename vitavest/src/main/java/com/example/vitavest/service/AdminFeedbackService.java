package com.example.vitavest.service;

import com.example.vitavest.model.Feedback;
import com.example.vitavest.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminFeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public List<Feedback> getAllFeedbacks() {
        return feedbackRepository.findAllByOrderByCreatedAtDesc();
    }

    public void deleteFeedback(Long id) {
        feedbackRepository.deleteById(id);
    }
}