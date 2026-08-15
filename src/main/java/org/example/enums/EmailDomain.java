package org.example.enums;

/**
 * Enum с доменами email для генерации случайных данных.
 */
public enum EmailDomain {

    GMAIL("gmail.com"),
    YAHOO("yahoo.com"),
    OUTLOOK("outlook.com"),
    MAIL_RU("mail.ru"),
    YANDEX("yandex.ru"),
    ICLOUD("icloud.com");

    private final String value;

    /**
     * Конструктор enum.
     *
     * @param value - значение домена
     */
    EmailDomain(String value) {
        this.value = value;
    }

    /**
     * Возвращает значение домена.
     *
     * @return String - значение домена
     */
    public String getValue() {
        return value;
    }

}
