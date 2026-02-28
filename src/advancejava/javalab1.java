package advancejava;

import java.util.Scanner;

public class javalab1 {

    public static void checkEven(int number) {
        if (number % 2 != 0) {
            throw new IllegalArgumentException(number + " is an odd number!");
        } else {
            System.out.println(number + " is even.");
        }
    }

  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter an integer: ");
        
        try {
            int userInput = sc.nextInt();
            checkEven(userInput);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a valid integer.");
        } finally {
            sc.close();
        }
    }
} 

