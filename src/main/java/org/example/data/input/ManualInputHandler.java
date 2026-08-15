package org.example.data.input;

import org.example.collection.CustomLinkedList;
import org.example.entity.User;
import org.example.validation.UserValidator;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * Обработчик ручного ввода данных.
 * Пользователь вводит данные с клавиатуры.
 * Заполняет кастомную коллекцию напрямую через стримы.
 *
 * @author Your Name
 * @version 1.0
 */
public class ManualInputHandler implements DataInputHandler {

    private final UserValidator validator;

    /**
     * Конструктор обработчика.
     */
    public ManualInputHandler() {
        this.validator = new UserValidator();
    }

    /**
     * Обрабатывает ручной ввод пользователей.
     * Запрашивает количество, затем данные каждого пользователя.
     *
     * @param scanner - сканер для чтения ввода
     * @return CustomLinkedList<User> - список введенных пользователей
     */
    @Override
    public CustomLinkedList<User> handleInput(Scanner scanner) {

        int size = InputUtils.readArraySize(scanner);

        // Напрямую заполняем кастомную коллекцию через стримы
        return IntStream.range(0, size)
                .mapToObj(i -> {

                    System.out.println("\nПользователь #" + (i + 1));
                    return createUserWithRetry(scanner);

                })
                .collect(CustomLinkedList.toCustomLinkedList());

    }

    /**
     * Создает пользователя с повторными попытками при ошибке валидации.
     *
     * @param scanner - сканер для чтения ввода
     * @return User - созданный пользователь
     */
    private User createUserWithRetry(Scanner scanner) {

        User user = null;

        while (user == null) {

            user = createUserFromInput(scanner);

            if (user == null) {

                System.out.println("❌ Ошибка валидации. Попробуйте снова.");
                System.out.println("Требования:");
                System.out.println("- Имя: минимум 2 символа, только буквы");
                System.out.println("- Пароль: минимум 6 символов, буквы и цифры");
                System.out.println("- Email: формат user@domain.com");

            }

        }

        return user;

    }

    /**
     * Создает пользователя из введенных данных.
     *
     * @param scanner - сканер для чтения ввода
     * @return User - созданный пользователь или null при ошибке
     */
    private User createUserFromInput(Scanner scanner) {

        try {

            System.out.print("Имя: ");
            String name = scanner.nextLine().trim();

            System.out.print("Пароль: ");
            String password = scanner.nextLine().trim();

            System.out.print("Email: ");
            String email = scanner.nextLine().trim();

            User.Builder builder = new User.Builder()
                    .name(name)
                    .password(password)
                    .email(email);

            if (validator.validate(builder)) {
                return builder.build();
            }

            return null;

        } catch (Exception e) {

            System.err.println("❌ Ошибка: " + e.getMessage());
            return null;

        }

    }

}
