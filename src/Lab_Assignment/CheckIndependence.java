package Lab_Assignment;
import java.time.Month;
import java.time.MonthDay;

public class CheckIndependence {
	public static void main(String[] args) {
        MonthDay independenceDay = MonthDay.of(Month.AUGUST, 15);
        MonthDay today = MonthDay.now();
        if (today.isBefore(independenceDay)) {
            System.out.println("Independence day is yet to come this year.");
        } else {
            System.out.println("Independence day was already celebrated this year.");
        }
    }

}
