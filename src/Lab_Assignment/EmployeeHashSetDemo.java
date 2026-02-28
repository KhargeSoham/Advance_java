package Lab_Assignment;

import java.util.HashSet;

class Employee {

    int employeeID;
    String employeeName;

    public Employee(int employeeID, String employeeName) {
        this.employeeID = employeeID;
        this.employeeName = employeeName;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Employee other = (Employee) obj;
        return this.employeeID == other.employeeID;
    }

    @Override
    public String toString() {
        return employeeID + " - " + employeeName;
    }
}

public class EmployeeHashSetDemo {

    public static void main(String[] args) {

        HashSet<Employee> employeeSet = new HashSet<>();

        Employee e1 = new Employee(101, "soham");
        Employee e2 = new Employee(102, "umesh");
        Employee e3 = new Employee(103, "niraj");

        employeeSet.add(e1);
        employeeSet.add(e2);
        employeeSet.add(e3);

        Employee e4 = new Employee(101, "soham duplicate");

        employeeSet.add(e4);

        System.out.println("Employees in HashSet:");
        for (Employee e : employeeSet) {
            System.out.println(e);
        }
    }
}
