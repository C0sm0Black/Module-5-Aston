package org.example.enums;

/**
 * Enum с фамилиями пользователей для генерации случайных данных.
 */
public enum LastName {

    SMITH("Smith"),
    JOHNSON("Johnson"),
    WILLIAMS("Williams"),
    BROWN("Brown"),
    JONES("Jones"),
    GARCIA("Garcia"),
    MILLER("Miller"),
    DAVIS("Davis"),
    RODRIGUEZ("Rodriguez"),
    MARTINEZ("Martinez"),
    ANDERSON("Anderson"),
    TAYLOR("Taylor"),
    THOMAS("Thomas"),
    MOORE("Moore"),
    JACKSON("Jackson"),
    MARTIN("Martin"),
    LEE("Lee"),
    THOMPSON("Thompson"),
    WHITE("White"),
    HARRIS("Harris"),
    CLARK("Clark"),
    LEWIS("Lewis"),
    WALKER("Walker"),
    YOUNG("Young");

    private final String value;

    /**
     * Конструктор enum.
     *
     * @param value - значение фамилии
     */
    LastName(String value) {
        this.value = value;
    }

    /**
     * Возвращает значение фамилии.
     *
     * @return String - значение фамилии
     */
    public String getValue() {
        return value;
    }

}
