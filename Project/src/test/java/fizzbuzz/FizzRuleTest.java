package fizzbuzz;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class FizzRuleTest {

    @ParameterizedTest
    @ValueSource(ints = {3, 6, 9, 12, 99})
    void returnsFizzForMultiplesOfThreeOnly(int number) {
        assertEquals("Fizz", FizzRule.apply(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 5, 15, 30, 100})
    void leavesOtherCasesToOtherRules(int number) {
        assertNull(FizzRule.apply(number));
    }
}
