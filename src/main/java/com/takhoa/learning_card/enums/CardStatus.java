package com.takhoa.learning_card.enums;

public enum CardStatus {
    UN_KNOW(1),
    KNOW_BUT_NOT_SURE(2),
    KNOW_CANT_USE(3),
    USABLE(4),
    MASTER(5);

    private final int value;

    CardStatus(int value) { this.value = value; }

    public int getValue() { return value; }
}
