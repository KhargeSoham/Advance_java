package streamAPI;

import java.util.function.*; 

public class PredifinedLambdas {
    public static void main(String[] args) {
        
      
        Predicate<String> isEmpty = s -> s.isEmpty();
        
     
        Consumer<String> upper = s -> System.out.println(s.toUpperCase());
        
       
        Function<Integer, Integer> cube = n -> n * n * n;
        
       
        Supplier<Long> time = () -> System.currentTimeMillis();

       
        String name = "soham";
        if (!isEmpty.test(name)) {
            upper.accept(name);                     
            System.out.println("cube of 2: " + cube.apply(2)); 
            System.out.println("Current Time: " + time.get());    
        }
    }
}
