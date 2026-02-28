package Lab_Assignment;
import java.text.NumberFormat;
import java.util.Locale;

public class ConvertCurrencyKorea {
	public static void main(String[] args) {
        double number = 123456.78;
        NumberFormat italianFormat = NumberFormat.getInstance(Locale.ITALY);
        System.out.println(italianFormat.format(number));
        NumberFormat koreanCurrency = NumberFormat.getCurrencyInstance(Locale.KOREA);
        System.out.println(koreanCurrency.format(number));
    }

}
