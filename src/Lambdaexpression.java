public class Lambdaexpression {
/*
 * few things for lambada expression is must 
 * it required interface
 * and without inbuild method of comparision it can so the comparison
 */
	public static void main(String[] args) {

		//Comparison comparison = (a, b) -> a.compareTo(b);
		
//		IntegerComparison comparison = (a, b) -> {
//            if (a > b) {
//                System.out.println(true); // Print for demonstration
//                return 1;
//            } else if (a < b) {
//                System.out.println(false); // Print for demonstration
//                return -1;
//            } else {
//                return 0;
//            }
//        };

		
//		IntegerComparison comparison = (a, b)  ->(a>b)?1:(a<b)?-1:0;
//		System.out.println(comparison.compare(5, 10));

		// Using the lambda expression
		//System.out.println(comparison.compare("BOB", "charlie")); // Output: -32
	}

//	interface Comparison {
//		int compare(String a, String b);
//	}
	interface IntegerComparison{
		
		 int compare(int a, int b);
		 
//if you have interface with conditonal logic to lambada expression it will give you the return type in
// in result as well		 
	}

}
