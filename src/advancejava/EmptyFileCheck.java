package advancejava;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
class FileEmptyException extends Exception {
    public FileEmptyException(String message) {
        super(message);
    }
}
public class EmptyFileCheck {

    public static void main(String[] args) {
        File file = new File("sample1.txt");
        try {
            checkFile(file);
        } catch (FileEmptyException e) {
            System.out.println("Exception: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO Exception: " + e.getMessage());
        }
    }
    static void checkFile(File file) throws IOException, FileEmptyException {
        FileReader fr = new FileReader(file);

        if (fr.read() == -1) {
            fr.close();
            throw new FileEmptyException("File is empty!");
        } else {
            System.out.println("File is not empty");
        }

        fr.close();
    }
}