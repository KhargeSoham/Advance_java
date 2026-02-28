package advancejava;

public class throwsdemo {

   
    public void demo(int num) throws Exception {
        if (num > 0) {
            System.out.println("number is positive: " + num);
        } else {
            System.out.println("number is negative: " + num);
            
            throw new Exception("Custom Error: Number cannot be negative.");
        }
    }

    public static void main(String[] args) {
        throwsdemo t = new throwsdemo();
        try {
           
            t.demo(-5);
        } catch (Exception e) {
            
            e.printStackTrace();
        }
    }
}