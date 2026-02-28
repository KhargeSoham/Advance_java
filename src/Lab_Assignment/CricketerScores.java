package Lab_Assignment;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CricketerScores {

    public static void main(String[] args) {

        Map<String, Integer> cricketerMap = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        cricketerMap.put("Virat", 14000);
        cricketerMap.put("Rohit", 15500);
        cricketerMap.put("Hardik", 5773);
        cricketerMap.put("Sachin", 18000);

        System.out.print("Enter batsman name to search: ");
        String name = sc.nextLine();

        if (cricketerMap.containsKey(name)) {
            System.out.println("Score of " + name + " is: " + cricketerMap.get(name));
        } else {
            System.out.println("Batsman not found in records.");
        }

        sc.close();
    }
}
