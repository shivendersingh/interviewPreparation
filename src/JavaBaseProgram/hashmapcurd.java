package JavaBaseProgram;

import java.util.HashMap;

public class hashmapcurd {
public static void main(String[] args) {
	  // Create a HashMap
    HashMap<Integer, String> map = new HashMap<>();

    // CREATE: Add key-value pairs
    map.put(1, "Apple");
    map.put(2, "Banana");
    map.put(3, "Grapes");
    System.out.println("After Creation: " + map);

    // READ: Get value by key
    String fruit = map.get(1);
    System.out.println("Value for key 1: " + fruit);

    // UPDATE: Modify the value associated with a key
    map.put(2, "Orange");
    System.out.println("After Update: " + map);

    // DELETE: Remove a key-value pair
    map.remove(3);
    System.out.println("After Deletion: " + map);
}
}
