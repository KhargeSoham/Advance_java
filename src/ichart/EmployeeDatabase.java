package ichart;

import java.util.HashMap;
import java.util.Scanner;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return name + " - " + salary;
    }
}

public class EmployeeDatabase {
    public static void main(String[] args) {

        HashMap<Integer, Employee> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1.Add  2.Update  3.Delete  4.View  5.Exit");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                System.out.print("Enter Name: ");
                String name = sc.next();
                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();
                map.put(id, new Employee(name, salary));
            }

            else if (choice == 2) {
                System.out.print("Enter ID to update: ");
                int id = sc.nextInt();
                if (map.containsKey(id)) {
                    System.out.print("Enter New Name: ");
                    String name = sc.next();
                    System.out.print("Enter New Salary: ");
                    double salary = sc.nextDouble();
                    map.put(id, new Employee(name, salary));
                } else {
                    System.out.println("Employee not found");
                }
            }

            else if (choice == 3) {
                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();
                map.remove(id);
            }

            else if (choice == 4) {
                System.out.println(map);
            }

            else {
                break;
            }
        }
        sc.close();
    }
}