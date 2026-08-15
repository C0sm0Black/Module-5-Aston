package org.example.enums;

public enum UserResponse {

    YES("y", "yes", true),
    NO("n", "no", false);

    private final String shortCode;
    private final String fullCode;
    private final boolean value;

    /**
     * Конструктор enum.
     *
     * @param shortCode - короткий код (y/n)
     * @param fullCode  - полный код (yes/no)
     * @param value     - булево значение
     */
    UserResponse(String shortCode, String fullCode, boolean value) {

        this.shortCode = shortCode;
        this.fullCode = fullCode;
        this.value = value;

    }

    /**
     * Возвращает короткий код.
     *
     * @return String - короткий код
     */
    public String getShortCode() {
        return shortCode;
    }

    /**
     * Возвращает полный код.
     *
     * @return String - полный код
     */
    public String getFullCode() {
        return fullCode;
    }

    /**
     * Возвращает булево значение.
     *
     * @return boolean - булево значение
     */
    public boolean getValue() {
        return value;
    }

    /**
     * Проверяет, является ли строка положительным ответом.
     *
     * @param input - входная строка
     * @return boolean - true если ответ "да"
     */
    public static boolean isYes(String input) {

        String normalized = input.trim().toLowerCase();
        return normalized.equals(YES.shortCode) || normalized.equals(YES.fullCode);

    }

    /**
     * Проверяет, является ли строка отрицательным ответом.
     *
     * @param input - входная строка
     * @return boolean - true если ответ "нет"
     */
    public static boolean isNo(String input) {

        String normalized = input.trim().toLowerCase();
        return normalized.equals(NO.shortCode) || normalized.equals(NO.fullCode);

    }

}
