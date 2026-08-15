package org.example.data.input;

import org.example.collection.CustomLinkedList;
import org.example.entity.User;

import java.util.Scanner;

/**
 * Интерфейс для обработчиков ввода данных.
 * Реализует паттерн Strategy для различных способов ввода.
 */
public interface DataInputHandler {

    /**
     * Обрабатывает ввод данных и возвращает список пользователей.
     *
     * @param scanner - сканер для чтения ввода
     * @return CustomLinkedList<User> - список пользователей
     */
    CustomLinkedList<User> handleInput(Scanner scanner);

}
