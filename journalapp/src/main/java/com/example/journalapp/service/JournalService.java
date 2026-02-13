package com.example.journalapp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.journalapp.dto.JournalRequest;
import com.example.journalapp.dto.JournalResponse;
import com.example.journalapp.entity.AppUser;
import com.example.journalapp.entity.JournalEntry;
import com.example.journalapp.repository.JournalRepository;
import com.example.journalapp.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JournalService {

    private final JournalRepository journalRepository;
    private final UserRepository userRepository;

    public JournalResponse create(String username, JournalRequest request) {

        AppUser user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        JournalEntry entry = JournalEntry.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .createdAt(LocalDateTime.now())
                .user(user)
                .build();

        JournalEntry saved = journalRepository.save(entry);

        return map(saved);
    }

    public List<JournalResponse> getUserJournals(String username) {

        return journalRepository.findByUserUsername(username)
                .stream()
                .map(this::map)
                .toList();
    }

    public List<JournalResponse> getAllJournals() {

        return journalRepository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    private JournalResponse map(JournalEntry entry) {
        return JournalResponse.builder()
                .id(entry.getId())
                .title(entry.getTitle())
                .content(entry.getContent())
                .createdAt(entry.getCreatedAt())
                .build();
    }
}
