package ru.itmo.pirsbd;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class CalculatorTest {

    Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator(10);
    }

    @Test
    void shouldSum() {
        assertEquals(20, calculator.calculate(10));
    }

    @Test
    void shouldWrite(@TempDir Path path) {
        assertThat(path)
            .isEmptyDirectory();
    }

    @ParameterizedTest
    @MethodSource("testCases")
    void shouldSumDifferent(int parameter, int expectation) {
        assertEquals(expectation, calculator.calculate(parameter));
    }

    @RepeatedTest(1_000)
    void randomShouldBeInRange() {
        assertThat(calculator.random())
            .isGreaterThanOrEqualTo(0)
            .isLessThan(10);
    }

    static Stream<Arguments> testCases() {
        return Stream.of(
            Arguments.argumentSet("Example 1", 5, 15),
            Arguments.argumentSet("Example 2", 0, 10),
            Arguments.argumentSet("Example 3", 1_000, 1_010)
        );
    }
}