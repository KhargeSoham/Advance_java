package Collectionframework;
import java.util.PriorityQueue;

public class priorityqueuedemo {
	
    public static void main(String[] args) {

        PriorityQueue<Integer> p1 = new PriorityQueue<>();
        p1.add(0);
        p1.add(1);
        p1.add(2);

        System.out.println("Priority Queue: " + p1);
        
        System.out.println("Highest Priority: " + p1.peek());

        System.out.println("Removed: " + p1.poll());

        System.out.println("After Removal: " + p1);
    }
}