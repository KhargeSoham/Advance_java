package streamAPI;
import java.util.HashMap;
import java.util.Map;

public class EmployeeSalaries {

    public static void main(String[] args) {
        
        Map<String, Double> employees = new HashMap<>();
        employees.put("Arjun ", 45000.0);
        employees.put("ram ", 62000.0);
        employees.put("bhim ", 48000.0);
        employees.put("Sahdev ", 55000.0);

        
        employees.forEach((name, salary) -> {
            if (salary < 50000) {
                employees.put(name, salary *50.0); 
            }
        });
        
        System.out.println("Updated Employee Salaries:");
        employees.forEach((name, salary) -> 
            System.out.println(name + ": " + String.format("%.2f", salary))
        );
    }
}
