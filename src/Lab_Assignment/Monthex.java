package Lab_Assignment;
import java.time.Month;
public class Monthex  {
    public static void main(String[] args) {
        for (Month month : Month.values()) {
            System.out.println(month + " " + month.length(false));
        }
    }
}