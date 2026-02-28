package advancejava;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.*;
import java.io.IOException;

public class Niopackage {

    public static void main(String[] args) {
        Path path = Paths.get("sample1.txt");
        
        // LOGIC: Buffer-oriented. Data moves: Channel -> Buffer -> App
        try (FileChannel channel = FileChannel.open(path, StandardOpenOption.READ)) {
            ByteBuffer buffer = ByteBuffer.allocate(1024);

            // Read a block of data into the buffer
            while (channel.read(buffer) != -1) {
                buffer.flip(); // LOGIC CHANGE: Must flip to start reading from buffer
                
                while (buffer.hasRemaining()) {
                    System.out.print((char) buffer.get());
                }
                
                buffer.clear(); // LOGIC CHANGE: Must clear to reuse buffer for next block
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
