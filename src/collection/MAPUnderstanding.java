package collection;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MAPUnderstanding {

	
	public static void main(String[] args) {
		char[] arrayofchar =  {'a','b','a','c','d','a','a','b','a','c','d','a'};
		List<Character> lischar = new ArrayList<>();
		for(char c : arrayofchar) {
			lischar.add(c);
		}
		Map<Character, Integer> freq =  new HashMap<>();
		for (Character character : lischar) {
			freq.put(character, freq.getOrDefault(character, 0) + 1);
		}
	
		System.out.println(freq);
	}
}
