package org.example.entity;

import java.util.Objects;

/**
 * Класс User представляет пользователя системы.
 * Содержит вложенный статический класс Builder для реализации паттерна Builder.
 */
public class User {

    private final String name;
    private final String password;
    private final String email;

    /**
     * Приватный конструктор, доступный только через Builder.
     *
     * @param builder - объект Builder с данными
     */
    private User(Builder builder) {

        this.name = builder.name;
        this.password = builder.password;
        this.email = builder.email;

    }

    /**
     * Вложенный статический класс Builder для создания объектов User.
     */
    public static class Builder {

        private String name;
        private String password;
        private String email;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        /**
         * Геттер Builder name
         */
        public String getName() {
            return name;
        }
        /**
         * Геттер Builder password
         */
        public String getPassword() {
            return password;
        }

        /**
         * Геттер Builder email
         */
        public String getEmail() {
            return email;
        }

        public User build() {

            // Валидация при построении
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Name cannot be empty");
            }

            if (password == null || password.length() < 6) {
                throw new IllegalArgumentException("Password must be at least 6 characters");
            }

            if (email == null || !email.contains("@")) {
                throw new IllegalArgumentException("Invalid email format");
            }

            return new User(this);

        }

    }

    /**
     * Геттер User name
     */
    public String getName() {
        return name;
    }

    /**
     * Геттер User password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Геттер User email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Сравнивает пользователей на равенство.
     *
     * @param o - объект для сравнения
     * @return boolean - true если объекты равны
     */
    @Override
    public boolean equals(Object o) {

        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;

        return Objects.equals(name, user.name) &&
                Objects.equals(password, user.password) &&
                Objects.equals(email, user.email);

    }

    /**
     * Возвращает хэш-код пользователя.
     *
     * @return int - хэш-код
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, password, email);
    }

    /**
     * Возвращает строковое представление пользователя.
     *
     * @return String - строковое представление
     */
    @Override
    public String toString() {
        return String.format("User{name='%s', email='%s', password='***'}", name, email);
    }

}
