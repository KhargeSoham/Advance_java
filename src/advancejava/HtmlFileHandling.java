package advancejava;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class HtmlFileHandling {
    public static void main(String[] args) {
        File htmlFile = new File("sample2.html");


        try (Scanner sc = new Scanner(System.in);
            
             FileWriter writer = new FileWriter(htmlFile, true)) {

           
            if (htmlFile.createNewFile()) {
                System.out.println("Created new HTML file: " + htmlFile.getName());
                
                writer.write("<!DOCTYPE html>\n<html>\n<body>\n");
            }

         
            System.out.print("Enter text to add to the HTML page: ");
            String userInput = sc.nextLine();

            
            writer.write("  <p>" + userInput + "</p>\n");
            
            System.out.println("Successfully added content to " + htmlFile.getName());

        } catch (IOException e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }
}
