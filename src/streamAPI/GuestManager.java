package streamAPI;
import java.util.ArrayList;
//import java.util.Comparator;

public class GuestManager {
    public static void main(String[] args) {
        
        ArrayList<String> guests = new ArrayList<>();
        guests.add("soham");
        guests.add("umesh");
        guests.add("niraj"); 
        guests.add("jatin"); 
        guests.removeIf(name -> name.startsWith("J"));
        guests.removeIf(name -> name.startsWith("j"));
        guests.sort((s1, s2) -> s2.compareTo(s1));
        System.out.println("list in Reverse order:");
        guests.forEach(name -> System.out.println("- " + name));
    }
}
