package Collectionframework;
import java.util.*;

class Employee implements Comparable<Employee> {
    int id;
    public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public int compareTo(Employee other) {
        return this.id - other.id;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + salary;
    }
}

public class EmployeeSortSystem {
    public static void main(String[] args) {
        ArrayList<Employee> list = new ArrayList<>();
        list.add(new Employee(103, "Amar", 50));
        list.add(new Employee(101, "Soham", 90));
        list.add(new Employee(102, "Omkar", 65));

        Collections.sort(list);
        System.out.println("Default ID Sort:");
        for (Employee e : list) System.out.println(e);

        list.sort((e1, e2) -> Double.compare(e2.salary, e1.salary)); //why we use Double:at time of accepting data in primitive type but at time comparet() method  
        System.out.println("\nSalary Sort (High to Low):");
        for (Employee e : list) System.out.println(e);
    }
}
