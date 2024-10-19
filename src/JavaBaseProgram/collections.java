package JavaBaseProgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

public class collections {

	public static void main(String[] args) {
//Integer[] arrayOfIntegers = {5, 2, 8, 1, 3, 8, 2};
//List<Integer> listOfIntegers = new ArrayList<>(Arrays.asList(arrayOfIntegers));
//SortedSet<Integer> sortedSet = new TreeSet<>(listOfIntegers);
//System.out.println("SortedSet: " + sortedSet);
String[] arrayOfStrings = { "banana", "apple", "orange", "banana", "apple", "grape" };
List<String> listOfStrings = new ArrayList<>(Arrays.asList(arrayOfStrings));
SortedSet<String> sortedSet = new TreeSet<>(listOfStrings);
System.out.println("SortedSet: " + sortedSet);
	}

}
