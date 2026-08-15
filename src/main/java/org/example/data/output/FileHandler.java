package org.example.data.output;

import org.example.collection.CustomLinkedList;
import org.example.entity.User;

import java.io.IOException;

/**
 * Интерфейс для обработчиков файлов.
 */
public interface FileHandler {

    /**
     * Читает пользователей из файла.
     *
     * @param filePath - путь к файлу
     * @return CustomLinkedList<User> - список пользователей
     * @throws IOException - при ошибке чтения
     */
    CustomLinkedList<User> readFromFile(String filePath) throws IOException;

    /**
     * Записывает пользователей в файл.
     * Если файл существует, данные добавляются в конец.
     *
     * @param users - список пользователей
     * @param filePath - путь к файлу
     * @throws IOException - при ошибке записи
     */
    void writeToFile(CustomLinkedList<User> users, String filePath) throws IOException;

    /**
     * Перезаписывает файл с пользователями.
     * Создает новый файл или перезаписывает существующий.
     *
     * @param users - список пользователей
     * @param filePath - путь к файлу
     * @throws IOException - при ошибке записи
     */
    void overwriteFile(CustomLinkedList<User> users, String filePath) throws IOException;

}
