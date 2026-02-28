package Lab_Assignment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class reversestring {
	public static void main(String[] args) {
        List<String> words = new ArrayList<>();
        words.add("Soham");
        words.add("Ram");
        words.add("Umesh");
        words.add("Niraj");

        Collections.reverse(words);
        System.out.println(words);
    }


}
