package org.example.strategy.sort;

import org.example.collection.CustomLinkedList;
import org.example.entity.User;

import java.util.Comparator;

/**
 * Интерфейс стратегии сортировки.
 * Реализует паттерн Strategy.
 */
public interface SortStrategy {

    /**
     * Сортирует список пользователей.
     *
     * @param users - список пользователей для сортировки
     * @param comparator - компаратор для сравнения пользователей
     */
    void sort(CustomLinkedList<User> users, Comparator<User> comparator);

}
