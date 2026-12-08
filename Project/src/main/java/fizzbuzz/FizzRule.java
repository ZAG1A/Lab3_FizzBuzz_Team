package fizzbuzz;

public class FizzRule {
    public static String apply(int number) {
        if (number % 3 == 0 && number % 5 != 0) {
            return "Fizz";
        }
        return null;
    }
}
