package com.takhoa.learning_card.dto;

import lombok.Data;

@Data
public class CardRequest {
    private String word;
    private String meaning;
    private String example;
    private String category;
    private Integer level;
    private Integer status;
}
