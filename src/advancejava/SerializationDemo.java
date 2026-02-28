package advancejava;

import java.io.*;

// Keep this class OUTSIDE the main class to avoid 'type already defined' issues
class Student implements Serializable {
    private static final long serialVersionUID = 1L; // Fixes serialVersionUID warning
    int id;
    String name;
    Double percentage;

    public Student(int id, String name, Double percentage) {
        this.id = id;
        this.name = name;
        this.percentage = percentage;
    }
}

public class SerializationDemo {
    public static void main(String[] args) {
        Student s = new Student(1, "Soham", 99.0);
        
        // Using try-with-resources fixes "Resource leak" warnings automatically
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("Student.txt"))) {
            oos.writeObject(s);
            System.out.println("Serialization successful.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
