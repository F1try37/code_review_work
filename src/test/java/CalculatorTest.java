import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(30, calculator.add(20, 10));
    }

    @Test
    void dif() {
        assertEquals(10, calculator.dif(20, 10));
    }

    @Test
    void div() {
        assertEquals(3, calculator.div(30, 10));
    }

    @Test
    void times() {
        assertEquals(200, calculator.times(20, 10));
    }

    @Test
    void solver() {
        assertEquals(1, calculator.solver());
    }
}