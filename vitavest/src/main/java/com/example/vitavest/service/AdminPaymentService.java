package com.example.vitavest.service;

import com.example.vitavest.model.Subscription;
import com.example.vitavest.repository.SubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminPaymentService {

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    public List<Subscription> getAllSubscriptions() {
        return subscriptionRepository.findAllByOrderByIdDesc();
    }
}