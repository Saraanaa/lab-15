package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: тэг")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг тоо")
    void multiplyNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    @DisplayName("multiply: int overflow Java-ийн wrap-around")
    void multiplyOverflowWraps() {
        assertEquals(-2, calc.multiply(Integer.MAX_VALUE, 2));
    }

    @Test
    @DisplayName("divide: энгийн тохиолдол")
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: бутархай үр дүнг бүхлээр тасална")
    void divideTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: тэгээр хуваахад алдаа шиднэ")
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(10, 0));
    }

    @Test
    @DisplayName("divide: MIN_VALUE / -1 Java-ийн int үр дүн")
    void divideMinimumValueByNegativeOne() {
        assertEquals(Integer.MIN_VALUE, calc.divide(Integer.MIN_VALUE, -1));
    }

    @Test
    @DisplayName("percentOf: хуваарьт эзлэх хувь")
    void percentOfBasic() {
        assertEquals(12.5, calc.percentOf(25, 200));
    }

    @Test
    @DisplayName("percentOf: хуваагч тэг үед")
    void percentOfByZero() {
        assertEquals(0, calc.percentOf(25, 0));
    }
}
