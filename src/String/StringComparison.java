package String;
public class StringComparison {
    public static void main(String[] args) {
        // Input strings
        String a = "1325.263";
        String b = "1325.359";

        // Convert to integers by truncating decimal parts
        int intA = (int) Double.parseDouble(a);
        int intB = (int) Double.parseDouble(b);
//        int intA =  Integer.valueOf(a);
//        int intB =  Integer.valueOf(b);
        

        // Check if they are equal
        if (intA == intB) {
            System.out.println("The integers are equal.");
        } else {
            System.out.println("The integers are not equal.");
        }

        // Print converted integers for reference
        System.out.println("Converted intA: " + intA);
        System.out.println("Converted intB: " + intB);
    }
}
