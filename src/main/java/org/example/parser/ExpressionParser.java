package org.example.parser;

import java.util.*;
import java.util.regex.*;
/**
 * Класс для разбора математического выражения на токены.
 * <p>
 * Преобразует строку, введённую пользователем, в список токенов,
 * которые затем используются для вычисления выражения.
 * <p>
 * Поддерживает:
 * <ul>
 *     <li>целые и дробные числа</li>
 *     <li>арифметические операции (+, -, *, /)</li>
 *     <li>скобки</li>
 *     <li>переменные</li>
 * </ul>
 *
 * Пример:
 * <pre>
 *     ExpressionParser parser = new ExpressionParser();
 *     List<Token> tokens = parser.tokenize("2 + x * 3");
 * </pre>
 */
public class ExpressionParser {

    private static final Pattern TOKEN_PATTERN =
            Pattern.compile("\\d+\\.?\\d*|[a-zA-Z]+|[()+\\-*/]");
    /**
     * Разбивает строку выражения на список токенов.
     *
     * @param expression строка с математическим выражением
     * @return список токенов
     */
    public List<Token> tokenize(String expression) {
        List<Token> tokens = new ArrayList<>();
        Matcher matcher = TOKEN_PATTERN.matcher(expression);

        while (matcher.find()) {
            String token = matcher.group();

            if (token.matches("\\d+\\.?\\d*")) {
                tokens.add(new Token(TokenType.NUMBER, token));
            } else if (token.matches("[a-zA-Z]+")) {
                tokens.add(new Token(TokenType.VARIABLE, token));
            } else if (token.equals("(")) {
                tokens.add(new Token(TokenType.LEFT_PAREN, token));
            } else if (token.equals(")")) {
                tokens.add(new Token(TokenType.RIGHT_PAREN, token));
            } else {
                tokens.add(new Token(TokenType.OPERATOR, token));
            }
        }

        return tokens;
    }
}