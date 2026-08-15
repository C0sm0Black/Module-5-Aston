package org.example.strategy.sort;

import org.example.collection.CustomLinkedList;
import org.example.entity.User;

import java.util.Comparator;

/**
 * Реализация быстрой сортировки.
 * Алгоритм использует разделение списка на подсписки.
 */
public class QuickSortStrategy implements SortStrategy {

    /**
     * Сортирует список пользователей методом быстрой сортировки.
     * Временная сложность: O(n log n) в среднем, O(n^2) в худшем случае
     *
     * @param users - список пользователей для сортировки
     * @param comparator - компаратор для сравнения
     */
    @Override
    public void sort(CustomLinkedList<User> users, Comparator<User> comparator) {

        if (users == null || users.isEmpty()) return;
        quickSort(users, 0, users.size() - 1, comparator);

    }

    /**
     * Рекурсивный метод быстрой сортировки.
     *
     * @param users - список пользователей
     * @param low - нижняя граница
     * @param high - верхняя граница
     * @param comparator - компаратор для сравнения
     */
    private void quickSort(CustomLinkedList<User> users, int low, int high, Comparator<User> comparator) {

        if (low < high) {

            int pi = partition(users, low, high, comparator);
            quickSort(users, low, pi - 1, comparator);
            quickSort(users, pi + 1, high, comparator);

        }

    }

    /**
     * Разделяет список на две части относительно опорного элемента.
     *
     * @param users - список пользователей
     * @param low - нижняя граница
     * @param high - верхняя граница
     * @param comparator - компаратор для сравнения
     * @return int - индекс опорного элемента
     */
    private int partition(CustomLinkedList<User> users, int low, int high, Comparator<User> comparator) {

        User pivot = users.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (comparator.compare(users.get(j), pivot) <= 0) {

                i++;
                swap(users, i, j);

            }

        }

        swap(users, i + 1, high);
        return i + 1;

    }

    /**
     * Меняет местами два элемента списка.
     *
     * @param users - список пользователей
     * @param i - индекс первого элемента
     * @param j - индекс второго элемента
     */
    private void swap(CustomLinkedList<User> users, int i, int j) {

        User temp = users.get(i);
        users.set(i, users.get(j));
        users.set(j, temp);

    }

}
