
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CalculatorTest {
    Calculator calculator = new Calculator();

    @Test
    void testAdd() {
        assertThat(calculator.findResult("add", "5", "3")).isEqualTo(8);
    }

    @Test
    void testSubstruct() {
        assertThat(calculator.findResult("subtract", "5", "3")).isEqualTo(2);
    }

    @Test
    void testMultiply() {
        assertThat(calculator.findResult("multiply", "5", "3")).isEqualTo(15);
    }

    @Test
    void testDivide() {
        assertThat(calculator.findResult("divide", "9", "3")).isEqualTo(3);
    }

    @Test
    void shouldThrowExceptionWhenInvalidOptionPassed() {
        assertThatThrownBy(() -> {
            calculator.findResult("invalid", "7", "10");
        }).isInstanceOf(IllegalArgumentException.class).hasMessage("unknown operation: invalid");
    }

    @Test
    void shouldThrowExceptionWhenInvalidArgumentPassed() {
        assertThat(calculator.findResult("add", "5", "abc")).isEqualTo(5);
    }
}
