package com.example.vitavest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    @Autowired
    private JdbcTemplate jdbc;

    public String getUserName(int userId) {
        try {
            return jdbc.queryForObject(
                "SELECT name FROM users WHERE id=?", String.class, userId);
        } catch (Exception e) { return "User"; }
    }

    public String getPlanName(int userId) {
        try {
            return jdbc.queryForObject(
                "SELECT p.plan_name FROM subscriptions s " +
                "JOIN plans p ON s.plan_id = p.id " +
                "WHERE s.user_id=? AND s.start_date<=NOW() AND s.end_date>=NOW()",
                String.class, userId);
        } catch (Exception e) { return "No Active Plan"; }
    }

    public String getPlanStatus(int userId) {
        try {
            Integer count = jdbc.queryForObject(
                "SELECT COUNT(*) FROM subscriptions " +
                "WHERE user_id=? AND start_date<=NOW() AND end_date>=NOW()",
                Integer.class, userId);
            return (count != null && count > 0) ? "ACTIVE" : "INACTIVE";
        } catch (Exception e) { return "INACTIVE"; }
    }

    public Timestamp getPlanEndDate(int userId) {
        try {
            return jdbc.queryForObject(
                "SELECT s.end_date FROM subscriptions s " +
                "JOIN plans p ON s.plan_id = p.id " +
                "WHERE s.user_id=? AND s.start_date<=NOW() AND s.end_date>=NOW()",
                Timestamp.class, userId);
        } catch (Exception e) { return null; }
    }

    public int getCheckinCount(int userId) {
        Integer count = jdbc.queryForObject(
            "SELECT COUNT(*) FROM checkins WHERE user_id=?", Integer.class, userId);
        return count != null ? count : 0;
    }

    public int getJournalCount(int userId) {
        Integer count = jdbc.queryForObject(
            "SELECT COUNT(*) FROM journals WHERE user_id=?", Integer.class, userId);
        return count != null ? count : 0;
    }

    public int getGoalCount(int userId) {
        Integer count = jdbc.queryForObject(
            "SELECT COUNT(*) FROM goals WHERE user_id=? AND completed=1", Integer.class, userId);
        return count != null ? count : 0;
    }

    public List<Map<String, Object>> getRecentCheckins(int userId) {
        return jdbc.queryForList(
            "SELECT mood_score, stress_level, created_at FROM checkins " +
            "WHERE user_id=? ORDER BY created_at DESC LIMIT 5", userId);
    }

    public List<Map<String, Object>> getRecentJournals(int userId) {
        return jdbc.queryForList(
            "SELECT title, created_at FROM journals " +
            "WHERE user_id=? ORDER BY created_at DESC LIMIT 5", userId);
    }

    public List<Map<String, Object>> getRecentFeedbacks(int userId) {
        return jdbc.queryForList(
            "SELECT id, message, status, created_at FROM feedback " +
            "WHERE user_id=? ORDER BY created_at DESC LIMIT 3", userId);
    }

    public void saveFeedback(int userId, String message) {
        jdbc.update(
            "INSERT INTO feedback (user_id, message, status) VALUES (?, ?, 'new')",
            userId, message);
    }

    public void deleteFeedback(int feedbackId, int userId) {
        jdbc.update(
            "DELETE FROM feedback WHERE id=? AND user_id=?",
            feedbackId, userId);
    }
}