package org.example.data.input;

import org.example.collection.CustomLinkedList;
import org.example.entity.User;
import org.example.enums.EmailDomain;
import org.example.enums.FirstName;
import org.example.enums.LastName;

import java.util.Random;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * Обработчик случайной генерации данных.
 * Генерирует случайных пользователей.
 * Заполняет кастомную коллекцию напрямую через стримы.
 *
 * @author Your Name
 * @version 1.0
 */
public class RandomInputHandler implements DataInputHandler {

    private final Random random = new Random();

    /**
     * Конструктор по умолчанию.
     */
    public RandomInputHandler() {
    }

    /**
     * Обрабатывает случайную генерацию пользователей.
     *
     * @param scanner - сканер для чтения ввода
     * @return CustomLinkedList<User> - список сгенерированных пользователей
     */
    @Override
    public CustomLinkedList<User> handleInput(Scanner scanner) {

        int size = InputUtils.readArraySize(scanner);

        // Напрямую заполняем кастомную коллекцию через стримы
        return IntStream.range(0, size)
                .mapToObj(i -> generateRandomUser())
                .collect(CustomLinkedList.toCustomLinkedList());
    }

    /**
     * Генерирует случайного пользователя.
     *
     * @return User - случайный пользователь
     */
    private User generateRandomUser() {

        String firstName = getRandomValue(FirstName.values()).getValue();
        String lastName = getRandomValue(LastName.values()).getValue();
        String domain = getRandomValue(EmailDomain.values()).getValue();

        return new User.Builder()
                .name(firstName + " " + lastName)
                .password(generatePassword())
                .email(generateEmail(firstName, lastName, domain))
                .build();

    }

    /**
     * Получает случайное значение из enum.
     *
     * @param values - массив значений enum
     * @return T - случайное значение
     */
    private <T extends Enum<T>> T getRandomValue(T[] values) {
        return values[random.nextInt(values.length)];
    }

    /**
     * Генерирует случайный пароль.
     * Пароль содержит минимум одну букву и одну цифру.
     *
     * @return String - случайный пароль
     */
    private String generatePassword() {

        StringBuilder password = new StringBuilder();
        int length = random.nextInt(8) + 8; // 8-15 символов

        // Гарантируем наличие буквы и цифры
        password.append((char) (random.nextInt(26) + 'a'));
        password.append((char) (random.nextInt(10) + '0'));

        for (int i = 2; i < length; i++) {

            int type = random.nextInt(3);

            switch (type) {

                case 0 -> password.append((char) (random.nextInt(26) + 'a'));
                case 1 -> password.append((char) (random.nextInt(26) + 'A'));
                default -> password.append((char) (random.nextInt(10) + '0'));

            }

        }

        return password.toString();

    }

    /**
     * Генерирует случайный email.
     *
     * @param firstName - имя пользователя
     * @param lastName  - фамилия пользователя
     * @param domain    - домен email
     * @return String - случайный email
     */
    private String generateEmail(String firstName, String lastName, String domain) {
        return firstName.toLowerCase() + "." + lastName.toLowerCase() +
                random.nextInt(100) + "@" + domain;
    }

}
