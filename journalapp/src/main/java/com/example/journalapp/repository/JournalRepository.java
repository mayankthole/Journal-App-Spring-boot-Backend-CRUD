package com.example.journalapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.journalapp.entity.JournalEntry;

public interface JournalRepository extends JpaRepository<JournalEntry, Long> {

    List<JournalEntry> findByUserUsername(String username);
}
