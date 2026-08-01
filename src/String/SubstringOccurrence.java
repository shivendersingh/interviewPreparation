package String;

public class SubstringOccurrence {
    public static void main(String[] args) {
        // Given string
        String input = "iphone10maciphone12airpodeiphone13";

        // Substring to find
        String substring = "iphone";

        // Initialize count and index
        int count = 0;
        int index = 0;

        // Loop to find all occurrences of the substring
        while ((index = input.indexOf(substring, index)) != -1) {
            count++;
            index++; // Move index forward to avoid overlapping matches
        }

        // Print the result
        System.out.println("The substring \"" + substring + "\" occurs " + count + " times in the given string.");
    }
}

