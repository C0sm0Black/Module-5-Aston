package org.example.strategy.sort;

import org.example.collection.CustomLinkedList;
import org.example.entity.User;

import java.util.Comparator;

/**
 * Реализация сортировки вставками.
 * Алгоритм строит отсортированную последовательность,
 * вставляя каждый новый элемент в правильную позицию.
 */
public class InsertionSortStrategy implements SortStrategy {

    /**
     * Сортирует список пользователей методом вставок.
     * Временная сложность: O(n^2)
     *
     * @param users - список пользователей для сортировки
     * @param comparator - компаратор для сравнения
     */
    @Override
    public void sort(CustomLinkedList<User> users, Comparator<User> comparator) {

        int n = users.size();

        for (int i = 1; i < n; i++) {

            User key = users.get(i);
            int j = i - 1;

            // Сдвигаем элементы, которые больше key, вправо
            while (j >= 0 && comparator.compare(users.get(j), key) > 0) {

                users.set(j + 1, users.get(j));
                j--;

            }

            users.set(j + 1, key);

        }

    }

}
