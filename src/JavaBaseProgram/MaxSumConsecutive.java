  package JavaBaseProgram;

public class MaxSumConsecutive  {

	public static void main(String[] args) {
		int[] array = {34, 5, 78, 23, 67, 8};

		// Initialize maxSum to the smallest possible value
		int maxSum = Integer.MIN_VALUE;
		int num1 = 0, num2 = 0;

		// Loop through the array to find the sum of consecutive numbers
		for (int i = 0; i < array.length - 1; i++) {
			int sum = array[i] + array[i + 1];

			// Update maxSum if a higher sum is found
			if (sum > maxSum) {
				maxSum = sum;
				num1 = array[i];
				num2 = array[i + 1];
			}
		System.out.println(i);
		}

		// Print the result
		System.out.println("Max sum of two consecutive numbers is: " + maxSum);
		System.out.println("Numbers are: " + num1 + " and " + num2);
	}
}

