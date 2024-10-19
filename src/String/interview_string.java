package String;

public class interview_string {

	public static void main(String[] args) {
	
		 String str = "abc!@#xyz%^123456";
	        
	        // Strings to store separated values
	        StringBuilder letters = new StringBuilder();
	        StringBuilder specialChars = new StringBuilder();
	        StringBuilder digits = new StringBuilder();
	        
	        // Iterate through each character in the string
	        for (int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);
	            
	            // Check if the character is a letter
	            if (Character.isLetter(ch)) {
	                letters.append(ch);
	            }
	            // Check if the character is a digit
	            else if (Character.isDigit(ch)) {
	                digits.append(ch);
	            }
	            // Otherwise, it's a special character
	            else {
	                specialChars.append(ch);
	            }
	        }
	        
	        // Print the separated strings
	        System.out.println("Letters: " + letters);
	        System.out.println("Special Characters: " + specialChars);
	        System.out.println("Digits: " + digits);

	}

}
