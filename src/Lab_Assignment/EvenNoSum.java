package Lab_Assignment;
import java.util.ArrayList;

public class EvenNoSum {
	 public static void main(String[] args) {
	        ArrayList<Integer> numbers = new ArrayList<>();
	        numbers.add(10);
	        numbers.add(15);
	        numbers.add(20);
	        numbers.add(25);
	        numbers.add(30);

	        int sum = 0;
	        for (int n : numbers) {
	            if (n % 2 == 0) {
	                sum += n;
	            }
	        }

	        System.out.println(sum);
	    }

}
