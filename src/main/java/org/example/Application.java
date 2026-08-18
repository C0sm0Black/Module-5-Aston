package org.example;


import org.example.collection.CustomLinkedList;
import org.example.data.input.DataInputHandler;
import org.example.data.input.FileInputHandler;
import org.example.data.input.ManualInputHandler;
import org.example.data.input.RandomInputHandler;
import org.example.entity.User;
import org.example.enums.*;
import org.example.comparator.UserComparator;
import org.example.data.output.FileHandler;
import org.example.data.output.FileOutputHandler;
import org.example.strategy.sort.*;
import org.example.strategy.sort.factory.EvenOddSortFactory;

import java.util.Scanner;

/**
 * Главный класс приложения для сортировки пользователей.
 * Реализует паттерн Strategy для сортировки и Builder для создания объектов.
 */
public class Application {

    private final DataInputHandler manualInputHandler;
    private final DataInputHandler randomInputHandler;
    private final DataInputHandler fileInputHandler;
    private final FileHandler fileHandler;

    private CustomLinkedList<User> users;
    private SortStrategy sortStrategy;
    private final Scanner scanner;
    private boolean isRunning;
    private boolean isDataLoaded;

    /**
     * Конструктор приложения.
     * Инициализирует все обработчики и начальное состояние.
     */
    public Application() {

        this.manualInputHandler = new ManualInputHandler();
        this.randomInputHandler = new RandomInputHandler();
        this.fileInputHandler = new FileInputHandler();
        this.fileHandler = new FileOutputHandler();

        this.users = new CustomLinkedList<>();
        this.sortStrategy = null;
        this.scanner = new Scanner(System.in);
        this.isRunning = true;
        this.isDataLoaded = false;

    }

    /**
     * Запускает основной цикл приложения.
     * Выполняется до тех пор, пока пользователь не выберет выход.
     */
    public void run() {

        System.out.println("🚀 Запуск приложения \"Сортировка пользователей\"");
        System.out.println("=".repeat(60));

        while (isRunning) {

            try {

                printMainMenu();
                MenuAction action = getMenuAction();
                handleMenuChoice(action);

            } catch (Exception e) {

                System.err.println("❌ Ошибка: " + e.getMessage());
                waitForEnter();

            }

        }

        System.out.println("👋 Программа завершена. До свидания!");
        scanner.close();

    }

    /**
     * Выводит главное меню приложения.
     */
    private void printMainMenu() {

        System.out.println("\n" + "=".repeat(60));
        System.out.println("ГЛАВНОЕ МЕНЮ");
        System.out.println("=".repeat(60));

        for (MenuAction action : MenuAction.values()) {
            System.out.printf("%d. %s%n", action.getCode(), action.getDisplayName());
        }

        System.out.println("=".repeat(60));
        System.out.print("Выберите опцию: ");

    }

    /**
     * Получает выбор пользователя из меню.
     * Валидирует ввод и возвращает соответствующее действие.
     *
     * @return MenuAction - выбранное действие или null при ошибке
     */
    private MenuAction getMenuAction() {

        while (true) {

            try {

                String input = scanner.nextLine().trim();
                int choice = Integer.parseInt(input);

                MenuAction action = MenuAction.fromCode(choice);

                if (action != null) {
                    return action;
                }

                System.out.print("❌ Введите корректный номер опции: ");

            } catch (NumberFormatException e) {
                System.out.print("❌ Ошибка: введите число: ");
            }

        }

    }

    /**
     * Обрабатывает выбранное действие из меню.
     *
     * @param action - действие для обработки
     */
    private void handleMenuChoice(MenuAction action) {

        String nameMenu = action.getDisplayName();

        switch (action) {

            case MANUAL_INPUT -> handleInput(manualInputHandler, nameMenu);
            case RANDOM_INPUT -> handleInput(randomInputHandler, nameMenu);
            case FILE_INPUT -> handleInput(fileInputHandler, nameMenu);
            case ADD_USERS -> handleAddUsers();
            case SELECT_STRATEGY -> handleSelectStrategy();
            case EXECUTE_SORT -> handleExecuteSort();
            case SHOW_USERS -> handleShowUsers();
            case SAVE_TO_FILE -> handleSaveToFile();
            case COUNT_OCCURRENCES -> handleCountOccurrences();
            case DEMONSTRATE -> demonstrateFeatures();
            case EXIT -> handleExit();

        }
    }

    /**
     * Обрабатывает ввод данных через указанный обработчик.
     *
     * @param handler - обработчик ввода данных
     * @param title   - заголовок для отображения
     */
    private void handleInput(DataInputHandler handler, String title) {

        System.out.println("\n" + title);
        System.out.println("-".repeat(40));

        CustomLinkedList<User> inputUsers = handler.handleInput(scanner);

        if (!inputUsers.isEmpty()) {

            users = inputUsers;
            isDataLoaded = true;

            System.out.println("\n✅ Загружено " + users.size() + " пользователей");
            displayUsers();

        } else {
            System.out.println("⚠️ Не удалось загрузить данные");
        }

        waitForEnter();

    }

    /**
     * Обрабатывает добавление пользователей к существующим.
     * Пользователь выбирает способ добавления и данные добавляются в конец коллекции.
     */
    private void handleAddUsers() {

        System.out.println(MenuAction.ADD_USERS.getDisplayName());
        System.out.println("-".repeat(40));

        if (!isDataLoaded) {
            System.out.println("⚠️ Сначала загрузите данные пользователей!");
            waitForEnter();
            return;
        }

        System.out.println("\nВыберите способ добавления:");
        System.out.println("1. Добавить вручную");
        System.out.println("2. Добавить случайных");
        System.out.println("3. Добавить из файла");
        System.out.print("Выберите способ: ");

        int choice;

        try {

            choice = Integer.parseInt(scanner.nextLine().trim());

        } catch (NumberFormatException e) {

            System.out.println("❌ Неверный выбор");
            waitForEnter();
            return;

        }

        CustomLinkedList<User> newUsers;

        switch (choice) {

            case 1 -> {

                System.out.println("\n📝 ДОБАВЛЕНИЕ ВРУЧНУЮ");
                newUsers = manualInputHandler.handleInput(scanner);

            }

            case 2 -> {

                System.out.println("\n🎲 ДОБАВЛЕНИЕ СЛУЧАЙНЫХ");
                newUsers = randomInputHandler.handleInput(scanner);

            }
            case 3 -> {

                System.out.println("\n📂 ДОБАВЛЕНИЕ ИЗ ФАЙЛА");
                newUsers = fileInputHandler.handleInput(scanner);

            }

            default -> {

                System.out.println("❌ Неверный выбор способа");
                waitForEnter();
                return;

            }

        }

        if (!newUsers.isEmpty()) {

            // Добавляем новых пользователей к существующим
            users.addAll(newUsers);

            System.out.println("\n✅ Добавлено " + newUsers.size() + " пользователей");
            System.out.println("📊 Всего пользователей: " + users.size());
            displayUsers();

        } else {
            System.out.println("⚠️ Не удалось добавить данные");
        }

        waitForEnter();

    }

    /**
     * Обрабатывает выбор стратегии сортировки.
     * Позволяет выбрать тип сортировки (обычная или чет/нечет).
     */
    private void handleSelectStrategy() {

        System.out.println("\n🎯 ВЫБОР СТРАТЕГИИ СОРТИРОВКИ");
        System.out.println("-".repeat(40));

        if (!isDataLoaded) {

            System.out.println("⚠️ Сначала загрузите данные пользователей!");
            waitForEnter();
            return;

        }

        System.out.println("\nВыберите тип сортировки:");
        System.out.println("1. Обычная сортировка (по 3 полям)");
        System.out.println("2. Сортировка четных/нечетных значений");
        System.out.print("Выберите тип: ");

        int sortType;

        try {

            sortType = Integer.parseInt(scanner.nextLine().trim());

        } catch (NumberFormatException e) {

            System.out.println("❌ Неверный выбор");
            waitForEnter();
            return;

        }

        if (sortType == 1) {
            handleRegularSortSelection();
        } else if (sortType == 2) {
            handleEvenOddSortSelection();
        } else {
            System.out.println("❌ Неверный выбор типа сортировки");
        }

        waitForEnter();

    }

    /**
     * Обрабатывает выбор обычной стратегии сортировки.
     */
    private void handleRegularSortSelection() {

        printSortMenu();
        SortAlgorithm algorithm = getSortAlgorithm();

        if (algorithm == null) {

            System.out.println("❌ Неверный выбор алгоритма");
            return;

        }

        sortStrategy = createSortStrategy(algorithm);
        System.out.println("✅ Выбрана стратегия: " + algorithm.getDisplayName());
        System.out.println("✅ Сортировка будет по: имя -> email -> пароль ");

    }

    /**
     * Обрабатывает выбор стратегии сортировки четных/нечетных значений.
     */
    private void handleEvenOddSortSelection() {

        printSortMenu();
        SortAlgorithm algorithm = getSortAlgorithm();

        if (algorithm == null) {
            System.out.println("❌ Неверный выбор алгоритма");
            return;
        }

        printNumericFieldMenu();
        NumericField numericField = getNumericField();

        if (numericField == null) {
            System.out.println("❌ Неверный выбор числового поля");
            return;
        }

        sortStrategy = EvenOddSortFactory.createStrategy(algorithm, numericField);
        System.out.println("✅ Выбрана стратегия: " + algorithm.getDisplayName() +
                " для четных значений " + numericField.getDisplayName());
    }

    /**
     * Выводит меню доступных алгоритмов сортировки.
     */
    private void printSortMenu() {

        System.out.println("\nДоступные алгоритмы сортировки:");

        for (SortAlgorithm algorithm : SortAlgorithm.values()) {
            System.out.printf("%d. %s%n", algorithm.getCode(), algorithm.getDisplayName());
        }

        System.out.print("Выберите алгоритм: ");

    }

    /**
     * Выводит меню доступных числовых полей.
     */
    private void printNumericFieldMenu() {

        System.out.println("\nВыберите числовое поле:");

        for (NumericField field : NumericField.values()) {
            System.out.printf("%d. %s%n", field.getCode(), field.getDisplayName());
        }

        System.out.print("Выберите поле: ");

    }

    /**
     * Получает выбранный алгоритм сортировки.
     *
     * @return SortAlgorithm - выбранный алгоритм или null
     */
    private SortAlgorithm getSortAlgorithm() {

        try {

            int choice = Integer.parseInt(scanner.nextLine().trim());
            return SortAlgorithm.fromCode(choice);

        } catch (NumberFormatException e) {
            return null;
        }

    }

    /**
     * Получает выбранное числовое поле.
     *
     * @return NumericField - выбранное поле или null
     */
    private NumericField getNumericField() {

        try {

            int choice = Integer.parseInt(scanner.nextLine().trim());
            return NumericField.fromCode(choice);

        } catch (NumberFormatException e) {
            return null;
        }

    }

    /**
     * Создает стратегию сортировки на основе выбранного алгоритма.
     *
     * @param algorithm - выбранный алгоритм
     * @return SortStrategy - созданная стратегия
     */
    private SortStrategy createSortStrategy(SortAlgorithm algorithm) {

        return switch (algorithm) {

            case BUBBLE_SORT -> new BubbleSortStrategy();
            case QUICK_SORT -> new QuickSortStrategy();
            case INSERTION_SORT -> new InsertionSortStrategy();

        };

    }

    /**
     * Выполняет сортировку пользователей.
     */
    private void handleExecuteSort() {

        System.out.println("\n🔄 ВЫПОЛНЕНИЕ СОРТИРОВКИ");
        System.out.println("-".repeat(40));

        if (!isDataLoaded || users.isEmpty()) {
            System.out.println("⚠️ Нет данных для сортировки!");
            waitForEnter();
            return;
        }

        if (sortStrategy == null) {
            System.out.println("⚠️ Сначала выберите стратегию сортировки!");
            waitForEnter();
            return;
        }

        UserComparator comparator = new UserComparator();

        System.out.println("⏳ Сортировка по: имя -> email -> пароль ...");
        sortStrategy.sort(users, comparator);

        System.out.println("✅ Сортировка выполнена успешно!");
        displayUsers();
        waitForEnter();
    }

    /**
     * Отображает список пользователей.
     */
    private void handleShowUsers() {

        System.out.println("\n👥 СПИСОК ПОЛЬЗОВАТЕЛЕЙ");
        System.out.println("-".repeat(40));

        if (!isDataLoaded) {

            System.out.println("⚠️ Сначала загрузите данные пользователей!");
            waitForEnter();
            return;

        }

        displayUsers();
        showStatistics();
        waitForEnter();

    }

    /**
     * Выводит пользователей в табличном формате.
     */
    private void displayUsers() {

        if (users.isEmpty()) {
            System.out.println("Список пуст");
            return;
        }

        System.out.println("\n" + "=".repeat(115));

        System.out.printf("%-5s %-25s %-45s %-10s %-15s %-15s%n",
                "#", "Имя", "Email", "Пароль", "Длина имени", "Четность");
        System.out.println("-".repeat(115));

        int index = 1;
        for (User user : users) {
            int nameLength = user.getName().length();
            String parity = nameLength % 2 == 0 ? "Четное" : "Нечетное";

            System.out.printf("%-5d %-25s %-45s %-10s %-15d %-15s%n",
                    index++,
                    user.getName(),
                    user.getEmail(),
                    maskPassword(user.getPassword()),
                    nameLength,
                    parity);
        }
        System.out.println("=".repeat(115));
    }

    /**
     * Маскирует пароль для безопасного отображения.
     *
     * @param password - исходный пароль
     * @return String - замаскированный пароль
     */
    private String maskPassword(String password) {
        if (password == null || password.length() <= 2) {
            return "***";
        }
        return password.charAt(0) + "***" + password.charAt(password.length() - 1);
    }

    /**
     * Выводит статистику по пользователям.
     */
    private void showStatistics() {
        if (users.isEmpty()) return;

        long totalUsers = users.size();
        long uniqueNames = users.stream().map(User::getName).distinct().count();
        long uniqueDomains = users.stream()
                .map(u -> u.getEmail().split("@")[1])
                .distinct()
                .count();
        long evenCount = users.stream()
                .filter(u -> u.getName().length() % 2 == 0)
                .count();
        long oddCount = totalUsers - evenCount;

        System.out.println("\n📊 Статистика:");
        System.out.println("  • Всего пользователей: " + totalUsers);
        System.out.println("  • Уникальных имен: " + uniqueNames);
        System.out.println("  • Уникальных доменов: " + uniqueDomains);
        System.out.println("  • С четной длиной имени: " + evenCount);
        System.out.println("  • С нечетной длиной имени: " + oddCount);
    }

    /**
     * Сохраняет пользователей в файл.
     */
    private void handleSaveToFile() {

        System.out.println(MenuAction.SAVE_TO_FILE.getDisplayName());
        System.out.println("-".repeat(40));

        if (!isDataLoaded || users.isEmpty()) {
            System.out.println("⚠️ Нет данных для сохранения!");
            waitForEnter();
            return;
        }

        System.out.print("Введите имя файла для сохранения: ");
        String filename = scanner.nextLine().trim();

        // Выбор режима сохранения
        System.out.println("\nВыберите режим сохранения:");
        System.out.println("1. Добавить в файл (append)");
        System.out.println("2. Перезаписать файл (overwrite)");
        System.out.print("Выберите режим: ");

        int mode;

        try {

            mode = Integer.parseInt(scanner.nextLine().trim());

        } catch (NumberFormatException e) {

            System.out.println("❌ Неверный выбор режима");
            waitForEnter();
            return;

        }

        try {

            if (mode == 1) {

                // Режим добавления
                fileHandler.writeToFile(users, filename);
                System.out.println("✅ Данные добавлены в файл: " + filename);

            } else if (mode == 2) {

                // Режим перезаписи
                fileHandler.overwriteFile(users, filename);
                System.out.println("✅ Файл перезаписан: " + filename);

            } else {
                System.out.println("❌ Неверный выбор режима");
            }

        } catch (Exception e) {
            System.err.println("❌ Ошибка сохранения: " + e.getMessage());
        }

        waitForEnter();

    }


    /**
     * Подсчитывает количество вхождений элемента в коллекцию.
     * Пользователь выбирает поле для поиска.
     * Использует многопоточность через Thread.
     */
    private void handleCountOccurrences() {

        System.out.println("\n🔍 ПОДСЧЕТ ВХОЖДЕНИЙ");
        System.out.println("-".repeat(40));

        if (!isDataLoaded || users.isEmpty()) {

            System.out.println("⚠️ Нет данных для поиска!");
            waitForEnter();
            return;

        }

        // Выбор поля для поиска
        System.out.println("\nВыберите поле для поиска:");
        System.out.println("1. По имени");
        System.out.println("2. По паролю");
        System.out.println("3. По email");
        System.out.print("Выберите поле: ");

        int fieldChoice;

        try {

            fieldChoice = Integer.parseInt(scanner.nextLine().trim());

        } catch (NumberFormatException e) {

            System.out.println("❌ Неверный выбор");
            waitForEnter();
            return;

        }

        if (fieldChoice < 1 || fieldChoice > 3) {

            System.out.println("❌ Неверный выбор поля");
            waitForEnter();
            return;

        }

        System.out.print("Введите значение для поиска: ");
        String searchValue = scanner.nextLine().trim();

        // Многопоточный подсчет вхождений
        long count = countOccurrencesMultithreaded(users, fieldChoice, searchValue);

        String fieldName = switch (fieldChoice) {

            case 1 -> "имени";
            case 2 -> "паролю";
            case 3 -> "email";
            default -> throw new IllegalStateException("Unexpected value: " + fieldChoice);

        };

        System.out.println("✅ Найдено пользователей по " + fieldName + " '" + searchValue + "': " + count);

        waitForEnter();

    }

    /**
     * Многопоточный метод подсчета вхождений элемента в коллекцию.
     * Разделяет коллекцию на части и обрабатывает каждую в отдельном потоке.
     *
     * @param users       - коллекция пользователей
     * @param fieldChoice - поле для поиска (1 - имя, 2 - пароль, 3 - email)
     * @param searchValue - значение для поиска
     * @return long - количество вхождений
     */
    private long countOccurrencesMultithreaded(CustomLinkedList<User> users, int fieldChoice, String searchValue) {

        int threadCount = Math.min(Runtime.getRuntime().availableProcessors(), 4);
        int size = users.size();

        // Если коллекция маленькая, считаем в одном потоке
        //if (size < 100) {
        //     return countInRange(users, 0, size, fieldChoice, searchValue);
        //  }

        // Массив для хранения результатов каждого потока
        long[] results = new long[threadCount];
        Thread[] threads = new Thread[threadCount];

        int chunkSize = (int) Math.ceil((double) size / threadCount);

        // Создаем и запускаем потоки
        for (int i = 0; i < threadCount; i++) {

            final int threadIndex = i;
            final int start = i * chunkSize;
            final int end = Math.min((i + 1) * chunkSize, size);

            if (start < end) {

                threads[i] = new Thread(() ->
                        results[threadIndex] = countInRange(users, start, end, fieldChoice, searchValue),
                        "CounterThread-" + (i + 1));

                threads[i].start();

            }

        }

        // Ожидаем завершения всех потоков
        for (Thread thread : threads) {

            if (thread != null) {

                try {

                    thread.join();

                } catch (InterruptedException e) {

                    System.err.println("❌ Поток прерван: " + e.getMessage());
                    Thread.currentThread().interrupt();

                }

            }

        }

        // Суммируем результаты
        long totalCount = 0;

        for (long result : results) {
            totalCount += result;
        }

        return totalCount;

    }

    /**
     * Подсчитывает вхождения в заданном диапазоне коллекции.
     *
     * @param users       - коллекция пользователей
     * @param start       - начальный индекс
     * @param end         - конечный индекс (исключительно)
     * @param fieldChoice - поле для поиска
     * @param searchValue - значение для поиска
     * @return long - количество вхождений в диапазоне
     */
    private long countInRange(CustomLinkedList<User> users, int start, int end, int fieldChoice, String searchValue) {

        long count = 0;

        for (int i = start; i < end; i++) {

            User user = users.get(i);

            String fieldValue = switch (fieldChoice) {

                case 1 -> user.getName();
                case 2 -> user.getPassword();
                case 3 -> user.getEmail();
                default -> throw new IllegalStateException("Unexpected value: " + fieldChoice);

            };

            if (fieldValue.equals(searchValue)) {
                count++;
            }

        }

        return count;

    }

    /**
     * Демонстрирует все возможности приложения.
     */
    private void demonstrateFeatures() {

        System.out.println("\n🎨 ДЕМОНСТРАЦИЯ ВОЗМОЖНОСТЕЙ");
        System.out.println("-".repeat(40));

        System.out.println("1. Создание через Builder:");
        User user1 = new User.Builder()
                .name("John Doe")
                .password("password123")
                .email("john.doe@example.com")
                .build();
        System.out.println("   " + user1);

        System.out.println("\n2. Демонстрация сортировки по 3 полям:");
        CustomLinkedList<User> demoUsers = CustomLinkedList.of(
                new User.Builder().name("Alice").password("pass1111").email("alice@test.com").build(),
                new User.Builder().name("Alice").password("pass11111").email("alice2@test.com").build(),
                new User.Builder().name("Alice").password("pass22222").email("alice@test.com").build(),
                new User.Builder().name("Bob").password("pass13333").email("bob@test.com").build(),
                new User.Builder().name("Charlie").password("pass12222").email("charlie@test.com").build()
        );

        System.out.println("   До сортировки:");

        for (User user : demoUsers) {
            System.out.println("   - " + user.getName() + " | " + user.getPassword() + " | " + user.getEmail());
        }

        SortStrategy sortStrategy = new BubbleSortStrategy();
        sortStrategy.sort(demoUsers, new UserComparator());

        System.out.println("\n   После сортировки ( -> email -> пароль):");

        for (User user : demoUsers) {
            System.out.println("   - " + user.getName() + " | " + user.getPassword() + " | " + user.getEmail());
        }

        waitForEnter();

    }

    /**
     * Обрабатывает выход из программы.
     */
    private void handleExit() {

        System.out.println("\n🚪 ВЫХОД ИЗ ПРОГРАММЫ");
        System.out.println("-".repeat(40));

        if (isDataLoaded && !users.isEmpty()) {

            System.out.print("Сохранить данные перед выходом? (y/n): ");
            String answer = scanner.nextLine().trim().toLowerCase();

            if (UserResponse.isYes(answer)) {

                System.out.print("Введите имя файла: ");
                String filename = scanner.nextLine().trim();

                try {

                    fileHandler.writeToFile(users, filename);
                    System.out.println("✅ Данные сохранены");

                } catch (Exception e) {
                    System.err.println("❌ Ошибка сохранения: " + e.getMessage());
                }

            }

        }

        System.out.print("Вы уверены, что хотите выйти? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (UserResponse.isYes(confirm)) {
            isRunning = false;
        } else {
            System.out.println("Продолжаем работу...");
        }

    }

    /**
     * Ожидает нажатия Enter для продолжения.
     */
    private void waitForEnter() {

        System.out.println("\nНажмите Enter для продолжения...");
        scanner.nextLine();


    }

    /**
     * Точка входа в программу.
     *
     * @param args - аргументы командной строки
     */
    public static void main(String[] args) {

        Application app = new Application();
        app.run();

    }

}