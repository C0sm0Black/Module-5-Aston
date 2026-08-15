package org.example.enums;

/**
 * Enum с регулярными выражениями для валидации.
 */
public enum ValidationPattern {

    NAME_PATTERN("^[A-Za-zА-Яа-я\\s\\-']+$"),
    EMAIL_PATTERN("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$"),
    PASSWORD_HAS_DIGIT(".*\\d.*"),
    PASSWORD_HAS_LETTER(".*[A-Za-zА-Яа-я].*");

    private final String value;

    ValidationPattern(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

}
