package org.example.parser;

/**
 * Класс, представляющий токен (элемент) выражения.
 * <p>
 * Токен — это минимальная единица выражения, например:
 * <ul>
 *     <li>число (123, 3.14)</li>
 *     <li>оператор (+, -, *, /)</li>
 *     <li>скобка ( или )</li>
 *     <li>переменная (x, y)</li>
 * </ul>
 */
public class Token {

    /** Тип токена */
    private final TokenType type;

    /** Значение токена в строковом виде */
    private final String value;

    /**
     * Создает новый токен.
     *
     * @param type тип токена
     * @param value значение токена
     */
    public Token(TokenType type, String value) {
        this.type = type;
        this.value = value;
    }

    /**
     * Возвращает тип токена.
     *
     * @return тип токена
     */
    public TokenType getType() {
        return type;
    }

    /**
     * Возвращает значение токена.
     *
     * @return значение токена
     */
    public String getValue() {
        return value;
    }
}
