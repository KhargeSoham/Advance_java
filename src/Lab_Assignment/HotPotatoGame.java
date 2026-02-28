package Lab_Assignment;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class HotPotatoGame {

    public static void main(String[] args) {

        Queue<String> players = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of players: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter player " + i + " name: ");
            players.add(sc.nextLine());
        }

        System.out.print("Enter number of passes before music stops: ");
        int passes = sc.nextInt();

        while (players.size() > 1) {

            for (int i = 1; i <= passes; i++) {
                String temp = players.poll();
                players.add(temp);
            }

            String eliminatedPlayer = players.poll();
            System.out.println("Eliminated player: " + eliminatedPlayer);
        }

        System.out.println("Winner is: " + players.peek());
        sc.close();
    }
}
