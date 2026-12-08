package fizzbuzz;

public class FizzBuzzRule {
    public static String apply(int number) {
        if (number % 3 == 0 && number % 5 == 0) {
            return "FizzBuzz";
        }
        return null;
    }
}
