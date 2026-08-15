package org.example.enums;

/**
 * Enum с именами пользователей для генерации случайных данных.
 */
public enum FirstName {

    JOHN("John"),
    JANE("Jane"),
    MICHAEL("Michael"),
    SARAH("Sarah"),
    DAVID("David"),
    EMMA("Emma"),
    JAMES("James"),
    OLIVIA("Olivia"),
    ROBERT("Robert"),
    SOPHIA("Sophia"),
    WILLIAM("William"),
    ISABELLA("Isabella"),
    THOMAS("Thomas"),
    MIA("Mia"),
    DANIEL("Daniel"),
    CHARLOTTE("Charlotte"),
    MATTHEW("Matthew"),
    AMELIA("Amelia"),
    ALEXANDER("Alexander"),
    VICTORIA("Victoria"),
    CHRISTOPHER("Christopher"),
    GRACE("Grace"),
    ANDREW("Andrew"),
    LILY("Lily");

    private final String value;

    /**
     * Конструктор enum.
     *
     * @param value - значение имени
     */
    FirstName(String value) {
        this.value = value;
    }

    /**
     * Возвращает значение имени.
     *
     * @return String - значение имени
     */
    public String getValue() {
        return value;
    }

}