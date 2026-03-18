package com.example.vitavest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class AdminDashboardService {

    @Autowired
    private JdbcTemplate jdbc;

    public int getTotalUsers() {
        Integer count = jdbc.queryForObject("SELECT COUNT(*) FROM users", Integer.class);
        return count != null ? count : 0;
    }

    public int getTotalCheckins() {
        Integer count = jdbc.queryForObject("SELECT COUNT(*) FROM checkins", Integer.class);
        return count != null ? count : 0;
    }

    public int getTotalJournals() {
        Integer count = jdbc.queryForObject("SELECT COUNT(*) FROM journals", Integer.class);
        return count != null ? count : 0;
    }

    public int getActiveSubs() {
        Integer count = jdbc.queryForObject(
            "SELECT COUNT(*) FROM subscriptions WHERE status='active'", Integer.class);
        return count != null ? count : 0;
    }

    public int getNewFeedback() {
        Integer count = jdbc.queryForObject(
            "SELECT COUNT(*) FROM feedback WHERE status='new'", Integer.class);
        return count != null ? count : 0;
    }

    public double getAvgMood() {
        Double avg = jdbc.queryForObject(
            "SELECT ROUND(AVG(mood_score),1) FROM checkins", Double.class);
        return avg != null ? avg : 0.0;
    }
}