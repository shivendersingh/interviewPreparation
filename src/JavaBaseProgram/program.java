package JavaBaseProgram;

public class program {

	public boolean palindrom(int num)
	{
		 int originalNumber = num; // Store the original number
	        int reversedNumber = 0; // Variable to store the reversed number

	        while (num > 0) {
	            int digit = num % 10; // Get the last digit
	            System.out.println(digit);
	            reversedNumber = reversedNumber * 10 + digit; // Build the reversed number
	            num /= 10; // Remove the last digit from the original number
	            System.out.println("value:-"+ num);
	        }

	        // Compare the original number with the reversed number
	        return originalNumber == reversedNumber;
	    }

	public static void main(String[] args) {
		
			System.out.println(new program().palindrom(131));
	}
}
