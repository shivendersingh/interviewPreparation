package String;

import java.util.HashMap;

public class occuranceofwords {

	public void occuranceofstring(String str) {
		

	public void findthedublicateword(String str) {

		HashMap<Character, Integer> mapstr = new HashMap<>();
		for (char ch : str.toCharArray()) {
			mapstr.put(ch, mapstr.getOrDefault(ch, 0) + 1);
		}
		System.out.println(mapstr.keySet());
		
		for(char ch: mapstr.keySet()) {
			if(mapstr.get(ch)>1) {
				System.out.println(ch);
			}
		}
	}

	public static void main(String[] args) {

		occuranceofwords obj = new occuranceofwords();
		obj.findthedublicateword("shivender");
		
	}
}
