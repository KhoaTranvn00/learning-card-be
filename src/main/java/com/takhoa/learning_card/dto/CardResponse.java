package com.takhoa.learning_card.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CardResponse {
    private Long id;
    private String word;
    private String meaning;
    private String example;
    private String category;
    private Integer level;
    private Integer status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
