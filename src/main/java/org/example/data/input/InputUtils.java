package org.example.data.input;

import java.util.Scanner;

/**
 * Утилитный класс для обработки ввода.
 */
public final class InputUtils {

    private InputUtils() {
    }

    public static int readArraySize(Scanner scanner) {

        while (true) {

            try {

                System.out.print("Введите количество пользователей: ");
                int size = Integer.parseInt(scanner.nextLine().trim());

                if (size > 0) {
                    return size;
                }

                System.out.println("❌ Размер должен быть больше 0");

            } catch (NumberFormatException e) {
                System.out.println("❌ Ошибка: введите число");
            }

        }

    }

}
