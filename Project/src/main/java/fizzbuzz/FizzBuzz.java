package fizzbuzz;

public class FizzBuzz {
    public static String convert(int number) {
        String result = FizzBuzzRule.apply(number);
        if (result != null) {
            return result;
        }

        result = FizzRule.apply(number);
        if (result != null) {
            return result;
        }

        result = BuzzRule.apply(number);
        if (result != null) {
            return result;
        }

        return String.valueOf(number);
    }
}
