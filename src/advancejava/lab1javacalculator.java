package advancejava;
import java.util.Scanner;


public class lab1javacalculator{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("enter first number: ");
            double num1 = sc.nextDouble();

            System.out.print("enter second number: ");
            double num2 = sc.nextDouble();

            System.out.print("enter an operator (+, -, *, /): ");
            char operator = sc.next().charAt(0);

            double result;

            switch (operator) {
                case '+': result = num1 + num2; 
                break;
                case '-': result = num1 - num2;
                break;
                case '*': result = num1 * num2; 
                break;
                case '/':
                    if (num2 == 0) {
                        throw new ArithmeticException("Division by zero exception.");
                    }
                    result = num1 / num2;
                    break;
                default:
                    System.out.println("Error");
                    return;
            }
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Invalid input");
        } finally {
            sc.close();
        }
    }
}
