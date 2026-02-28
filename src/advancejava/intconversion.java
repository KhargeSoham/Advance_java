package advancejava;
import java.util.Scanner;

public class intconversion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String userinput = null;

        System.out.print("Enter a value: ");
        userinput = sc.nextLine();

        try {
            int num = Integer.parseInt(userinput);
        } catch (NumberFormatException e) {
            System.out.println("The input is not a valid number (it might be empty or text).");
        } catch (NullPointerException e) {
            System.out.println("The variable was never initialized (it is null).");
        }
        
        finally {
            System.out.println("Program execution completed.");
        }
    }
}