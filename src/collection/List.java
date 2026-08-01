package collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class List {

	public static void main(String[] args) {

		String[] arrayofstring = { "urmila", "shivender", "singh", "Girija", "ShivMangal", "Neelender", "singh" };

		java.util.List<String> lis = new ArrayList<>(Arrays.asList(arrayofstring));

		Set<String> seen = new HashSet<>();
		Set<String> dublicates = new LinkedHashSet();
		int count = 0;
		for (String string : lis) {
			if (seen.add(string)) {
				dublicates.add(string);
				count++;
			}

		}
		System.out.println(dublicates +" "+count);
//		for (String string : lis) {
//			System.out.println(string);
//		}

	}

}
