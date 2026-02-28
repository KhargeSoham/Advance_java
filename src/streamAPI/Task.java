package streamAPI;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task {
	public static void main(String[] args) {
		List<Student2> students = new ArrayList<Student2>();
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter student data (Enter roll no. as -1 to exit): ");
		for (;;) {
			System.out.print("Enter student roll no.: ");
			int roll = sc.nextInt();
			if (roll == -1)
				break;
			sc.nextLine();
			System.out.print("Enter student name: ");
			String name = sc.nextLine();
			System.out.print("Enter student percentage: ");
			double percent = sc.nextDouble();
			Student2 s = new Student2(roll, name, percent);
			students.add(s);
		}

//		System.out.println("List of students over 50%: ");
//		students.stream().filter(s -> s.getPercent() > 50.0).forEach(System.out::println);
		
		List<Character> initials = students.stream()
                .map(st -> st.getName().toUpperCase().charAt(0))
                .collect(Collectors.toList());

        System.out.println("Initials: " + initials);
		
		
		sc.close();
	}
}