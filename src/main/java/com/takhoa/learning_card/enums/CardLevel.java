package com.takhoa.learning_card.enums;

public enum CardLevel {
    VERY_LESS_USE(1),
    LESS_USE(2),
    NORMAL(3),
    COMMON(4),
    POPULAR(5);

    private final int value;

    CardLevel(int value) { this.value = value; }

    public int getValue() { return value; }
}
