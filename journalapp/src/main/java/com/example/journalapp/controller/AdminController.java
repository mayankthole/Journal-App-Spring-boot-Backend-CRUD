package com.example.journalapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.journalapp.dto.JournalResponse;
import com.example.journalapp.service.JournalService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final JournalService service;

    @GetMapping("/journals")
    public List<JournalResponse> getAll() {
        return service.getAllJournals();
    }
}
