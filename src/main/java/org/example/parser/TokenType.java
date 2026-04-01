package org.example.parser;

/**
 * Перечисление типов токенов, используемых при разборе выражения.
 */
public enum TokenType {

    /** Число */
    NUMBER,

    /** Арифметический оператор (+, -, *, /) */
    OPERATOR,

    /** Открывающая скобка "(" */
    LEFT_PAREN,

    /** Закрывающая скобка ")" */
    RIGHT_PAREN,

    /** Переменная (например, x, y) */
    VARIABLE,

    /** Функция (например, sin, cos) */
    FUNCTION
}
