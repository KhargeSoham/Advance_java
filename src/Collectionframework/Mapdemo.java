package Collectionframework;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Hashtable;
import java.util.Map;

public class Mapdemo {

    public static void main(String[] args) {
        System.out.println("Inserted values of HashMap:");
        	
        Map<Integer, String> hashMap = new HashMap<>();
        hashMap.put(1, "Apple");
        hashMap.put(2, "Banana");
        hashMap.put(null, "Kiwi");
        hashMap.put(4, null); 
        
        System.out.println(hashMap); 
        
        System.out.println("\nInserted values of LinkedHashMap:");
        
        Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(11, "xyz");
        linkedHashMap.put(22, "sham");
        linkedHashMap.put(33, "ravi");
        linkedHashMap.put(44, "soham");
        
        System.out.println(linkedHashMap); 
        
        System.out.println("\nInserted values of Hashtable:");
        
        Map<Integer, String> hashTable = new Hashtable<>(); 
        hashTable.put(110, "xy");
        hashTable.put(220, "sh");
        hashTable.put(330, "ra");
        hashTable.put(440, "so");
        
        System.out.println(hashTable);
    }
}
