package String;

public class AddingtheCharacterInString {

	public String Adddingcharinstring(String str, int indexwhereyouwantaddthecharacter, char addchar){
		 StringBuilder result = new StringBuilder();
	       boolean firstEFound = false;

	        for (int i = 0; i < str.length(); i++) {
	            char currentChar = str.charAt(i);
	            result.append(currentChar);

	            // Check if the current character is 'e' and it's the first occurrence
	            if (currentChar == 'e' && !firstEFound) {
	                result.append('a'); // Add 'a' after the first 'e'
	                firstEFound = true; // Mark the first 'e' as found
	            }
	        }

	        return result.toString();

	}
	public static void main(String[] args) {
		
		System.out.println(new AddingtheCharacterInString().Adddingcharinstring("chandrshekhar", 6, 'a'));	
		
	}
}
