package fizzbuzz;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzRuleTest {
    @ParameterizedTest
    @ValueSource(ints = {15, 30, 45, 60, 90})
    void returnsFizzBuzzForMultiplesOfBoth(int number) {
        assertEquals("FizzBuzz", FizzBuzzRule.apply(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 5, 10, 99, 100})
    void leavesOtherCasesToOtherRules(int number) {
        assertNull(FizzBuzzRule.apply(number));
    }
}
