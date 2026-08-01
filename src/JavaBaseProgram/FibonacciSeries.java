 package JavaBaseProgram;

public class FibonacciSeries {
	public static void printFibonacci(int n) {
        int first = 0, second = 1;
        if (n >= 1) {
            System.out.print(first); // Print the first term
        }
        if (n >= 2) {
            System.out.print(", " + second); // Print the second term
        }
        
        // Generate remaining Fibonacci terms
        for (int i = 3; i <= n; i++) {
            int next = first + second;
            System.out.print(", " + next);
            first = second;
            second = next;
        }
        System.out.println(); // Move to a new line after printing the series
    }
	public static void main(String[] args) {
		
		new FibonacciSeries().printFibonacci(8);
	}
}
