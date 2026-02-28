package advancejava;

import java.io.*;

public class readfilehandling {
    public static void main(String[] args) {
        File f = new File("sample1.txt");

        try {
            if (f.createNewFile()) {
                System.out.println("File created: " + f.getName());
            } else {
                System.out.println("File already exists.");
            }

            // SECTION 1: WRITING TO THE FILE
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
                 BufferedWriter writer = new BufferedWriter(new FileWriter(f, true))) {

                System.out.println("Enter your paragraph (Type 'EXIT' on a new line to save):");

                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.equalsIgnoreCase("EXIT")) {
                        break;
                    }
                    writer.write(line);
                    writer.newLine(); 
                }
                System.out.println("Successfully saved.");
            }

            
            System.out.println("\n--- Content of the file ---");
            try (BufferedReader fileReader = new BufferedReader(new FileReader(f))) {
                String fileLine;
                while ((fileLine = fileReader.readLine()) != null) {
                    System.out.println(fileLine);
                }
            }

        } catch (IOException e) {
            System.err.println("An I/O error occurred: " + e.getMessage());
        }
    }
}
