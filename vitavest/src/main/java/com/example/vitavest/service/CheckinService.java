package com.example.vitavest.service;

import com.example.vitavest.model.Checkin;
import com.example.vitavest.model.User;
import com.example.vitavest.repository.CheckinRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CheckinService {

    @Autowired
    private CheckinRepository checkinRepository;

    public void saveCheckin(User user, int mood, int stress, String note) {
        Checkin checkin = new Checkin();
        checkin.setUser(user);
        checkin.setMoodScore(mood);
        checkin.setStressLevel(stress);
        checkin.setNote(note);
        checkinRepository.save(checkin);
    }
}