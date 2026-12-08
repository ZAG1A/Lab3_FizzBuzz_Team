package fizzbuzz;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzTest {
    @ParameterizedTest
    @CsvSource({
        "1, 1",
        "2, 2",
        "3, Fizz",
        "5, Buzz",
        "6, Fizz",
        "10, Buzz",
        "15, FizzBuzz",
        "30, FizzBuzz",
        "99, Fizz",
        "100, Buzz"
    })
    void convertsNumbersUsingTeamRules(int number, String expected) {
        assertEquals(expected, FizzBuzz.convert(number));
    }
}
