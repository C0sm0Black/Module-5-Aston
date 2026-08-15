package org.example.validation;

import org.example.entity.User;
import org.example.enums.ValidationConfig;
import org.example.enums.ValidationPattern;

/**
 * Валидатор для проверки корректности данных пользователя.
 */
public class UserValidator {

    public boolean validate(User.Builder builder) {

        return validateName(builder.getName()) &&
                validatePassword(builder.getPassword()) &&
                validateEmail(builder.getEmail());

    }

    /**
     * Валидирует имя пользователя.
     * @param name - имя для проверки
     * @return true если имя валидно
     */
    public boolean validateName(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        String trimmedName = name.trim();

        if (trimmedName.length() < ValidationConfig.MIN_NAME_LENGTH.getValue() ||
            trimmedName.length() > ValidationConfig.MAX_NAME_LENGTH.getValue()) {
            return false;
        }

        // Проверяем, что имя содержит только буквы, пробелы и дефисы
        return trimmedName.matches(ValidationPattern.NAME_PATTERN.getValue());

    }



    /**
     * Валидирует email пользователя.
     * @param password - email для проверки
     * @return true если email валиден
     */
    public boolean validatePassword(String password) {

        if (password == null || password.isEmpty()) {
            return false;
        }

        if (password.length() < ValidationConfig.MIN_PASSWORD_LENGTH.getValue() ||
                password.length() > ValidationConfig.MAX_PASSWORD_LENGTH.getValue()) {
            return false;
        }

        // Проверяем, что пароль содержит хотя бы одну цифру
        boolean hasDigit = password.matches(ValidationPattern.PASSWORD_HAS_DIGIT.getValue());
        // Проверяем, что пароль содержит хотя бы одну букву
        boolean hasLetter = password.matches(ValidationPattern.PASSWORD_HAS_LETTER.getValue());

        return hasDigit && hasLetter;

    }

    /**
     * Валидирует email пользователя.
     * @param email - email для проверки
     * @return true если email валиден
     */
    public boolean validateEmail(String email) {

        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        return email.trim().matches(ValidationPattern.EMAIL_PATTERN.getValue());

    }

}
