package fizzbuzz;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    @Test
    void printsOneResultPerNumberFromOneToOneHundred() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();

        try (PrintStream replacement =
                new PrintStream(captured, true, StandardCharsets.UTF_8)) {
            System.setOut(replacement);
            Main.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        String[] lines = captured.toString(StandardCharsets.UTF_8)
                .lines().toArray(String[]::new);

        assertEquals(100, lines.length);
        assertEquals("1", lines[0]);
        assertEquals("Fizz", lines[2]);
        assertEquals("Buzz", lines[4]);
        assertEquals("FizzBuzz", lines[14]);
        assertEquals("94", lines[93]);
        assertEquals("Fizz", lines[98]);
        assertEquals("Buzz", lines[99]);
    }
}
