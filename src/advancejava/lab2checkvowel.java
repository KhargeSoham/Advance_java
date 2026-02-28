package advancejava;

import java.util.Scanner; // FIXED: Added missing import

public class lab2checkvowel {
    static void checkVowels(String str) throws Exception {
        
        if (!str.matches(".*[AEIOUaeiou].*")) {
            throw new Exception("String does not contain any vowels");
        } else {
            System.out.println("String contains vowels");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        try {
            checkVowels(input);
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}

