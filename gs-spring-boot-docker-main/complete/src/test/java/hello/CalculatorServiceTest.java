package hello;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorServiceTest {

    // Метод, який реально використовується в контролері
    private double calculate(String expression) {
        try {
            Expression exp = new ExpressionBuilder(expression).build();
            return exp.evaluate();
        } catch (Exception e) {
            return Double.NaN;
        }
    }

    // ТЕСТ 1: ПРОХОДИТЬ – 1+1 = 2
    @Test
    public void testCalculate_1plus1_returns2() {
        double result = calculate("1+1");
        assertEquals(2.0, result, 0.001, "1+1 має дорівнювати 2");
    }

    // ТЕСТ 2: ЗАВЖДИ ПРОВАЛЮЄТЬСЯ – 5-1 = 2 (але насправді = 4)
   /* @Test
    public void testCalculate_5minus1_returns2() {
        double result = calculate("5-1");
        assertEquals(2.0, result, 0.001, "5-1 має дорівнювати 2 (помилка!)");
        // Насправді поверне 4.0 → тест провалиться
    }*/
}