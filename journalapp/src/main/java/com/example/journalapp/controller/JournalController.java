package com.example.journalapp.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.journalapp.dto.JournalRequest;
import com.example.journalapp.dto.JournalResponse;
import com.example.journalapp.service.JournalService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/journal")
@RequiredArgsConstructor
public class JournalController {

    private final JournalService service;

    @PostMapping
    public JournalResponse create(@RequestBody JournalRequest request,
                                  Authentication authentication) {
        return service.create(authentication.getName(), request);
    }

    @GetMapping
    public List<JournalResponse> myJournals(Authentication authentication) {
        return service.getUserJournals(authentication.getName());
    }
}
