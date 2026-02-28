package streamAPI;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Listexample {

    public static void main(String[] args) {
        List<Integer> num = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("How many numbers? ");
        int count = sc.nextInt();

        for (int i = 0; i < count; i++) {
            num.add(sc.nextInt());
        }

        System.out.println("Original List: " + num);
        
        num.stream().filter(n -> n % 2 == 0).forEach(System.out::println);
           
        sc.close();
    }
}
