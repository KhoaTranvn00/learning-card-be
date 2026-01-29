package com.takhoa.learning_card.dto;

import lombok.Data;
import com.takhoa.learning_card.enums.Operation;

@Data
public class CardSearchCriteria {
    private String word;
    private String category;
    private Integer level;
    private Operation levelOp; // eq, gt, gte, lt, lte
    private Integer status;
    private Operation statusOp; // eq, gt, gte, lt, lte
}
