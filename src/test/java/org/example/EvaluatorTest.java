package org.example;
import org.example.evaluator.Evaluator;
import org.example.parser.ExpressionParser;
import org.example.parser.Token;
import org.example.util.VariableResolver;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class EvaluatorTest {

    @Test
    void testSimpleExpression() {
        ExpressionParser parser = new ExpressionParser();
        List<Token> tokens = parser.tokenize("2+3");

        Evaluator evaluator = new Evaluator(Collections.emptyMap());
        double result = evaluator.evaluate(tokens);

        assertEquals(5.0, result);
    }

    @Test
    void testWithVariables() {
        ExpressionParser parser = new ExpressionParser();
        List<Token> tokens = parser.tokenize("a+b");

        Map<String, Double> vars = Map.of("a", 2.0, "b", 3.0);

        Evaluator evaluator = new Evaluator(vars);
        double result = evaluator.evaluate(tokens);

        assertEquals(5.0, result);
    }
}