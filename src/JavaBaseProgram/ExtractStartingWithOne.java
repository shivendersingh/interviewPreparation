package JavaBaseProgram;

import java.util.ArrayList;
import java.util.List;

public class ExtractStartingWithOne {
	  public static void main(String[] args) {
	        int[] a = {123, 900, 170, 12, 11, 677, 1334, 87};
	        
	        // List to store numbers starting with '1'
	        List<Integer> result = new ArrayList<>();
	        
	        for (int num : a) {
	            // Convert number to string to check the starting character
	            String numStr = String.valueOf(num);
	            
	            // Check if the first character is '1'
	            if (numStr.startsWith("1")) {
	                result.add(num);
	            }
	        }
	        
	        // Print the result
	        System.out.println("Numbers starting with '1': " + result);
	    }
}
