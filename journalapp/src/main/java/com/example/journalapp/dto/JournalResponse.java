package com.example.journalapp.dto;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class JournalResponse {

    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
}
