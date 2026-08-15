package org.example.data.input;

import org.example.collection.CustomLinkedList;
import org.example.entity.User;
import org.example.validation.UserValidator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.stream.Stream;

/**
 * Обработчик ввода данных из файла.
 * Читает пользователей из текстового файла.
 * Заполняет кастомную коллекцию напрямую через стримы.
 *
 * @author Your Name
 * @version 1.0
 */
public class FileInputHandler implements DataInputHandler {

    private final UserValidator validator;

    /**
     * Конструктор обработчика.
     */
    public FileInputHandler() {
        this.validator = new UserValidator();
    }

    /**
     * Обрабатывает ввод данных из файла.
     *
     * @param scanner - сканер для чтения пути к файлу
     * @return CustomLinkedList<User> - список пользователей из файла
     */
    @Override
    public CustomLinkedList<User> handleInput(Scanner scanner) {

        System.out.print("Введите путь к файлу: ");
        String filePath = scanner.nextLine().trim();

        try {

            return readUsersFromFile(filePath);

        } catch (IOException e) {

            System.err.println("❌ Ошибка чтения файла: " + e.getMessage());
            return new CustomLinkedList<>();

        }

    }

    /**
     * Читает пользователей из файла через стримы.
     * Формат файла: имя;пароль;email (по одному пользователю на строку)
     *
     * @param filePath - путь к файлу
     * @return CustomLinkedList<User> - список пользователей
     * @throws IOException - при ошибке чтения файла
     */
    private CustomLinkedList<User> readUsersFromFile(String filePath) throws IOException {

        // Напрямую заполняем кастомную коллекцию через стримы из файла
        try (Stream<String> lines = Files.lines(Paths.get(filePath))) {

            return lines
                    .map(String::trim)
                    .filter(line -> !line.isEmpty() && !line.startsWith("#"))
                    .map(line -> line.split(";"))
                    .filter(parts -> parts.length == 3)
                    .map(parts -> new User.Builder()
                            .name(parts[0].trim())
                            .password(parts[1].trim())
                            .email(parts[2].trim())
                            .build())
                    .filter(this::isValidUser)
                    .collect(CustomLinkedList.toCustomLinkedList());

        }

    }

    /**
     * Проверяет валидность пользователя.
     *
     * @param user - пользователь для проверки
     * @return boolean - true если пользователь валиден
     */
    private boolean isValidUser(User user) {

        return validator.validate(new User.Builder()
                .name(user.getName())
                .password(user.getPassword())
                .email(user.getEmail()));

    }

}
