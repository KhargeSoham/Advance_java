package advancejava;

import java.io.FileReader;
import java.io.IOException;

public class FileCharCounter {
    public static void main(String[] args) {
      
        String sourcePath = "sample1.txt";
        int charCount = 0;

       
        try (FileReader fileReader = new FileReader(sourcePath)) {
            int currentByte;

            System.out.println("--- File Content ---");

          
            while ((currentByte = fileReader.read()) != -1) {
                
                System.out.print((char) currentByte);
                
           
                charCount++;
            }

            System.out.println("\n--------------------");
            System.out.println("Total number of characters present: " + charCount);

        } catch (IOException error) {
            System.out.println("An error occurred while reading the file.");
            error.printStackTrace();
        }
    }
}
