package Lab_Assignment;
import java.util.function.UnaryOperator;

public class LambdaString {
    public static void main(String[] args) {
        UnaryOperator<String> toUpperCase = s -> s.toUpperCase();
        UnaryOperator<String> toLowerCase = s -> s.toLowerCase();
        UnaryOperator<String> reverse = s -> new StringBuilder(s).reverse().toString();

        String input = "Soham Kharge";

        System.out.println("Original: " + input);
        System.out.println("Uppercase: " + toUpperCase.apply(input));
        System.out.println("Lowercase: " + toLowerCase.apply(input));
        System.out.println("Reversed: " + reverse.apply(input));
    }
}