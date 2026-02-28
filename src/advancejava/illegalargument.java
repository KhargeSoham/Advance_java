package advancejava;
import java.util.Scanner;

public class illegalargument  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a value :");
        
      
        String input = sc.nextLine(); 
        
        try {
           
            int value = Integer.parseInt(input); 
            System.out.println("Successful input: " + value);
        } catch (NumberFormatException e) {
            
            throw new IllegalArgumentException("Invalid input! Expected integer but received: \"" + input + "\"");
        } finally {
            sc.close();
        }
    }
}


//package advancejava;
//import java.util.*;
//
//
//class IllegalArgument extends Exception {
//
//    public IllegalArgument() {
//       System.out.println("IllegalArgument error");
//    }
//}
//public class illegalargument
//{
//    
//    static int acceptInteger(String input) throws IllegalArgument {
//
//        try {
//            return Integer.parseInt(input);
//        } catch (NumberFormatException e) {
//            // Throw custom checked exception
//            throw new IllegalArgument();
//        }
//    }
//    
//    
//    
//	public static void main(String[] args) {
//	Scanner sc = new Scanner(System.in);
//        System.out.print("Enter an integer: ");
//        String userInput = sc.nextLine();
//
//        try {
//            
//            int number = acceptInteger(userInput);
//            System.out.println("Valid integer entered: " + number);
//        } catch (IllegalArgument e) {
//            System.out.println(e.getMessage());
//        }
//	}
//}