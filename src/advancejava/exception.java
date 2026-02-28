package advancejava;
public class exception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=10;
		int b=0;
		System.out.println("Division start");
		try {
			System.out.println("Division: "+a/b);
		}catch(Exception e) {
			System.out.println("Divide by zero error message: "+e.getMessage());
		}
		
		finally {
			System.out.println("After the Execution");
		}
		
		
	}
	

}