import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calc = new Calculator();

    private final Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(30, calculator.add(20, 10));
        assertEquals(5, calc.add(2, 3));
        assertEquals(0, calc.add(0, 0));
        assertEquals(-3, calc.add(-1, -2));
        assertEquals(2, calc.add(-3, 5));
        assertEquals(Integer.MAX_VALUE, calc.add(Integer.MAX_VALUE, 0));
    }

    @Test
    void dif() {
        assertEquals(10, calculator.dif(20, 10));
        assertEquals(2, calc.dif(5, 3));
        assertEquals(0, calc.dif(7, 7));
        assertEquals(-1, calc.dif(3, 4));
        assertEquals(8, calc.dif(5, -3));
        assertEquals(Integer.MIN_VALUE, calc.dif(Integer.MIN_VALUE, 0));
    }

    @Test
    void div() {
        assertEquals(3, calculator.div(30, 10));
        assertEquals(2, calc.div(6, 3));
        assertEquals(3, calc.div(10, 3));
        assertEquals(-2, calc.div(-6, 3));
        assertEquals(0, calc.div(1, 2));

        assertThrows(ArithmeticException.class, () -> calc.div(5, 0));
        assertThrows(ArithmeticException.class, () -> calc.div(0, 0));
    }

    @Test
    void times() {
        assertEquals(200, calculator.times(20, 10));
        assertEquals(6, calc.times(2, 3));
        assertEquals(0, calc.times(0, 100));
        assertEquals(-6, calc.times(-2, 3));
        assertEquals(6, calc.times(-2, -3));
        assertEquals(1, calc.times(1, 1));
    }

    @Test
    void solver() {
        assertEquals(10, calc.solver());
    }
}