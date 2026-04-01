package org.example.util;
import org.example.parser.Token;
import org.example.parser.TokenType;
import java.util.*;

public class VariableResolver {

    public Map<String, Double> resolve(List<Token> tokens) {
        Map<String, Double> vars = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        for (Token token : tokens) {
            if (token.getType() == TokenType.VARIABLE && !vars.containsKey(token.getValue())) {
                System.out.print("Enter value for " + token.getValue() + ": ");
                vars.put(token.getValue(), scanner.nextDouble());
            }
        }

        return vars;
    }
}
