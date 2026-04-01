package org.example.evaluator;
import org.example.parser.Token;
import java.util.*;

/**
 * Класс для вычисления математических выражений.
 * <p>
 * Поддерживает:
 * <ul>
 *     <li>Арифметические операции: +, -, *, /</li>
 *     <li>Переменные</li>
 *     <li>Скобки</li>
 * </ul>
 *
 * Пример использования:
 * <pre>
 *     Evaluator evaluator = new Evaluator(vars);
 *     double result = evaluator.evaluate(tokens);
 * </pre>
 *
 */
public class Evaluator {

    private final Map<String, Double> variables;

    public Evaluator(Map<String, Double> variables) {
        this.variables = variables;
    }
    /**
     * Вычисляет значение выражения.
     *
     * @param tokens список токенов (разобранное выражение)
     * @return результат вычисления
     */
    public double evaluate(List<Token> tokens) {
        Stack<Double> values = new Stack<>();
        Stack<String> ops = new Stack<>();

        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    values.push(Double.parseDouble(token.getValue()));
                    break;

                case VARIABLE:
                    if (!variables.containsKey(token.getValue())) {
                        throw new RuntimeException("Unknown variable: " + token.getValue());
                    }
                    values.push(variables.get(token.getValue()));
                    break;

                case OPERATOR:
                    while (!ops.isEmpty() && precedence(ops.peek()) >= precedence(token.getValue())) {
                        applyOp(values, ops.pop());
                    }
                    ops.push(token.getValue());
                    break;

                case LEFT_PAREN:
                    ops.push("(");
                    break;

                case RIGHT_PAREN:
                    while (!ops.peek().equals("(")) {
                        applyOp(values, ops.pop());
                    }
                    ops.pop();
                    break;
            }
        }

        while (!ops.isEmpty()) {
            applyOp(values, ops.pop());
        }

        return values.pop();
    }

    private void applyOp(Stack<Double> values, String op) {
        double b = values.pop();
        double a = values.pop();

        switch (op) {
            case "+": values.push(a + b); break;
            case "-": values.push(a - b); break;
            case "*": values.push(a * b); break;
            case "/": values.push(a / b); break;
        }
    }

    private int precedence(String op) {
        return (op.equals("+") || op.equals("-")) ? 1 : 2;
    }
}
