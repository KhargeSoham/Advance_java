package advancejava;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;


public class DeserializationDemo {

    public static void main(String[] args) {
        String filename = "Student.txt";
        
        // Use try-with-resources to automatically close the streams
        try (FileInputStream fis = new FileInputStream(filename);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            
            // readObject() restores the object from the file
            // We must cast the returned Object to the Student class
            Student s = (Student) ois.readObject();
            
            // Output the restored data
            System.out.println("Deserialization Successful!");
            System.out.println("ID: " + s.id);
            System.out.println("Name: " + s.name);
            System.out.println("Percentage: " + s.percentage + "%");
            
        } catch (IOException e) {
            System.err.println("Error: Problem reading from file.");
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            System.err.println("Error: Student class definition not found.");
            e.printStackTrace();
        }
    }
}
