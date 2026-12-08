package fizzbuzz;

public class BuzzRule {
    public static String apply(int number) {
        if (number % 5 == 0 && number % 3 != 0) {
            return "Buzz";
        }
        return null;
    }
}
