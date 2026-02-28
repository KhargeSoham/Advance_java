package advancejava;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class binaryreadfile {

	public static void main(String[] args) throws IOException {
		
		String filename = "image.jpg";
		File f = new File(filename);
		
		try {
			FileInputStream fis = new FileInputStream(f);
			boolean bytes;
			int bytecount = 0;
			
			while(bytes = fis.read() != -1) {
				bytecount ++;
			}
			System.out.println("File size :" + bytecount + "bytes.");
			
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}
		
	}

}