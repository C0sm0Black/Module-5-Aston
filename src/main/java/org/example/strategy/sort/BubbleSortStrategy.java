package org.example.strategy.sort;

import org.example.collection.CustomLinkedList;
import org.example.entity.User;

import java.util.Comparator;

/**
 * Реализация сортировки пузырьком.
 */
public class BubbleSortStrategy implements SortStrategy {

    /**
     * Сортирует список пользователей методом пузырька.
     *
     * @param users - список для сортировки
     * @param comparator - компаратор для сравнения
     */
    @Override
    public void sort(CustomLinkedList<User> users, Comparator<User> comparator) {

        int n = users.size();
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {

            swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                if (comparator.compare(users.get(j), users.get(j + 1)) > 0) {
                    swap(users, j, j + 1);
                    swapped = true;
                }

            }

            if (!swapped) break;

        }

    }

    /**
     * Меняет местами два элемента списка.
     *
     * @param users - список
     * @param i - индекс первого элемента
     * @param j - индекс второго элемента
     */
    private void swap(CustomLinkedList<User> users, int i, int j) {

        User temp = users.get(i);
        users.set(i, users.get(j));
        users.set(j, temp);

    }

}
