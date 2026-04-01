package org.example;
import org.example.evaluator.Evaluator;
import org.example.parser.ExpressionParser;
import org.example.parser.Token;
import org.example.util.VariableResolver;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExpressionParser parser = new ExpressionParser();

        System.out.print("Enter expression: ");
        String input = scanner.nextLine();

        try {
            List<Token> tokens = parser.tokenize(input);

            VariableResolver resolver = new VariableResolver();
            Map<String, Double> variables = resolver.resolve(tokens);

            Evaluator evaluator = new Evaluator(variables);
            double result = evaluator.evaluate(tokens);

            System.out.println("Result: " + result);

        } catch (Exception e) {
            System.out.println("Error: invalid expression");
        }
    }
}