package com.example.vitavest.service;

import com.example.vitavest.model.Journal;
import com.example.vitavest.model.User;
import com.example.vitavest.repository.JournalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JournalService {

    @Autowired
    private JournalRepository journalRepository;

    public void saveJournal(User user, String title, String content) {
        Journal journal = new Journal();
        journal.setUser(user);
        journal.setTitle(title);
        journal.setContent(content);
        journalRepository.save(journal);
    }
}