package org.example.enums;


/**
 * Enum с действиями пользователя в главном меню.
 * Каждое действие имеет код и отображаемое имя.
 */
public enum MenuAction {

    MANUAL_INPUT(1, "📝 Ручной ввод пользователей"),
    RANDOM_INPUT(2, "🎲 Случайная генерация пользователей"),
    FILE_INPUT(3, "📂 Загрузка из файла"),
    ADD_USERS(4, "➕ Добавить пользователей к существующим"),
    SELECT_STRATEGY(5, "🎯 Выбор стратегии сортировки"),
    EXECUTE_SORT(6, "🔄 Выполнить сортировку"),
    SHOW_USERS(7, "👥 Показать пользователей"),
    SAVE_TO_FILE(8, "💾 Сохранить в файл"),
    COUNT_OCCURRENCES(9, "🔍 Подсчитать вхождения"),
    DEMONSTRATE(10, "🎨 Демонстрация возможностей"),
    EXIT(0, "🚪 Выход");

    private final int code;
    private final String displayName;

    /**
     * Конструктор enum.
     *
     * @param code - числовой код действия
     * @param displayName - отображаемое имя
     */
    MenuAction(int code, String displayName) {

        this.code = code;
        this.displayName = displayName;

    }

    /**
     * Возвращает код действия.
     *
     * @return int - код действия
     */
    public int getCode() {
        return code;
    }

    /**
     * Возвращает отображаемое имя.
     *
     * @return String - отображаемое имя
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Находит действие меню по коду.
     *
     * @param code - код действия
     * @return MenuAction - найденное действие или null
     */
    public static MenuAction fromCode(int code) {

        for (MenuAction action : values()) {

            if (action.getCode() == code) {
                return action;
            }

        }

        return null;

    }

}
