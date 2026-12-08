package fizzbuzz;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class BuzzRuleTest {

    @ParameterizedTest
    @ValueSource(ints = {5, 10, 20, 25, 100})
    void returnsBuzzForMultiplesOfFiveOnly(int number) {
        assertEquals("Buzz", BuzzRule.apply(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 6, 15, 30, 99})
    void leavesOtherCasesToOtherRules(int number) {
        assertNull(BuzzRule.apply(number));
    }
}
