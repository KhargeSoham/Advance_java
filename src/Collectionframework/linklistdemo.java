package Collectionframework;
import java.util.LinkedList;//for ArrayList change to import java.util.ArrayList;

public class linklistdemo{
   

    public static void main(String[] args) {
        Student1 s1 = new Student1(101, "soham", 85.5);
        Student1 s2 = new Student1(102, "umesh", 92.0);
        Student1 s3 = new Student1(103, "ram", 78.5);
       
        LinkedList<Student1> studList = new LinkedList<Student1>();//for ArrayList change to ArrayList
        studList.add(s1);
        studList.add(s2);
        studList.add(s3);

        System.out.println("Total students: " + studList.size());
        System.out.println("----------------------------");

        for (Student1 s : studList) {
            System.out.println("Student id: " + s.rollno);
            System.out.println("Student Name: " + s.name);
            System.out.println("Student percentage: " + s.percent);
            System.out.println("----------------------------");
        }
    }
}
