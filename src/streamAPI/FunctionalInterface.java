package streamAPI;

public class FunctionalInterface implements TestInterface {
 
    
//    public int add(int a, int b) { 
//        System.out.println("Hi from Implement");
//        return a + b;
//    }
//
//    public static void main(String args[]) {
//        FunctionalInterface obj = new FunctionalInterface();
//        
//        int resultObj = obj.add(5, 5); 
//        System.out.println("Object Result: " + resultObj);
//
//        TestInterface t1 = (a, b) -> a + b;
//        int res = t1.add(10, 20);
//        System.out.println("Lambda Result: " + res);
//    }
	
	
	 public boolean checkEven(int n) { 
	        System.out.println("Checking " + n + " via Class Implementation:");
	        return n % 2 == 0;
	    }
	 public static void main(String args[]) {
	        
	        FunctionalInterface obj = new FunctionalInterface();
	        boolean resultObj = obj.checkEven(10); 
	        System.out.println("Is 10 even? " + resultObj);

	        System.out.println("----------------------------");

	       
	        TestInterface t1 = (n) -> n % 2 == 0;
	        
	        int numberToTest = 15;
	        if (t1.checkEven(numberToTest)) {
	            System.out.println(numberToTest + " is Even (via Lambda)");
	        } else {
	            System.out.println(numberToTest + " is Odd (via Lambda)");
	        }
	    }
}
