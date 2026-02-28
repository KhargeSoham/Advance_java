package advancejava;
import java.util.Scanner;

public class nullpointerexception {
	public static void main(String[] args) {
		int arr[] = new int[4];
		Scanner sc= new Scanner(System.in);
		try {
			for(int i=0;i<=5;i++) {
				System.out.println("Enter the numbers for array:");
				arr[i]=sc.nextInt();
			}
		} catch (ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
			System.out.println("Array index out of bound occured :("+e);
			
		} 
		sc.close();
		
	}
}