package advancejava;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Filehandling {
    public static void main(String[] args) {
        File f = new File("sample1.txt");

  
        try {
            if (f.createNewFile()) {
                System.out.println("File created: " + f.getName());
            } else {
                System.out.println("File already exists.");
            }

            
            try (Scanner sc = new Scanner(System.in); 
                 FileWriter f1 = new FileWriter(f,true)) {  
                
                System.out.print("Enter text to save: ");
                String str = sc.nextLine(); 
                
                f1.write("\n"+str);
                System.out.println("Successfully wrote to the file.");
            }

            
        } catch (IOException e) {
            System.err.println("An I/O error occurred: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }
}
