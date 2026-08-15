package org.example.data.output;

import org.example.collection.CustomLinkedList;
import org.example.entity.User;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Обработчик записи данных в файл.
 * Поддерживает два режима:
 * 1. Добавление в существующий файл (append)
 * 2. Перезапись файла (overwrite)
 */
public class FileOutputHandler implements FileHandler {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Конструктор по умолчанию.
     */
    public FileOutputHandler() {
    }

    /**
     * Читает пользователей из файла.
     *
     * @param filePath - путь к файлу
     * @return CustomLinkedList<User> - список пользователей
     * @throws IOException - при ошибке чтения
     */
    @Override
    public CustomLinkedList<User> readFromFile(String filePath) throws IOException {

        CustomLinkedList<User> users = new CustomLinkedList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;
            while ((line = reader.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] parts = line.split(";");

                if (parts.length == 3) {

                    users.add(new User.Builder()
                            .name(parts[0].trim())
                            .password(parts[1].trim())
                            .email(parts[2].trim())
                            .build());

                }

            }

        }

        return users;

    }

    /**
     * Записывает пользователей в файл в режиме добавления.
     * Если файл существует, данные добавляются в конец файла.
     * Если файл не существует, он создается.
     *
     * @param users - список пользователей
     * @param filePath - путь к файлу
     * @throws IOException - при ошибке записи
     */
    @Override
    public void writeToFile(CustomLinkedList<User> users, String filePath) throws IOException {

        // FileWriter с параметром true включает режим добавления
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath, true))) {

            writer.println("# === Добавлено: " + LocalDateTime.now().format(FORMATTER) + " ===");

            for (User user : users) {

                writer.println(user.getName() + ";" +
                        user.getPassword() + ";" +
                        user.getEmail());

            }

            writer.println("# === Конец добавления ===");
            writer.println();

        }

    }

    /**
     * Перезаписывает файл с пользователями.
     * Создает новый файл или полностью перезаписывает существующий.
     *
     * @param users - список пользователей
     * @param filePath - путь к файлу
     * @throws IOException - при ошибке записи
     */
    @Override
    public void overwriteFile(CustomLinkedList<User> users, String filePath) throws IOException {

        // FileWriter без параметра append перезаписывает файл
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {

            writer.println("# === Создано: " + LocalDateTime.now().format(FORMATTER) + " ===");
            writer.println("# Формат: имя;пароль;email");

            for (User user : users) {

                writer.println(user.getName() + ";" +
                        user.getPassword() + ";" +
                        user.getEmail());
            }

        }

    }

}
