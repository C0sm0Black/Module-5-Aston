package org.example.enums;

public enum ValidationConfig {

    MIN_NAME_LENGTH(2),
    MAX_NAME_LENGTH(100),
    MIN_PASSWORD_LENGTH(6),
    MAX_PASSWORD_LENGTH(50);

    private final int value;

    ValidationConfig(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

}
