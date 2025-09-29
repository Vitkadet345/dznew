

import org.junit.jupiter.api.Test;
import ru.netology.javaqa.javaqamvn.services.VacationCalculator;

import static org.junit.jupiter.api.Assertions.*;

class VacationCalculatorTest {
    private VacationCalculator calculator = new VacationCalculator();

    @Test
    void testFirstExample() {
        // Проверяем первый пример из условия
        assertEquals(3, calculator.calculateVacations(10000, 3000, 20000));
    }

    @Test
    void testSecondExample() {
        // Проверяем второй пример из условия
        assertEquals(2, calculator.calculateVacations(100000, 60000, 150000));
    }

    @Test
    void testEdgeCase() {
        // Проверяем граничные условия
        assertEquals(0, calculator.calculateVacations(5000, 10000, 10000));
    }

    @Test
    void testEdgeCases() {
        // Проверяем граничные условия
        assertEquals(12, calculator.calculateVacations(1000000, 1000, 1000));
    }
}
