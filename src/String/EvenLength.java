package String;

public class EvenLength {

	public void Evenoccuranceword(String str)
	{
		String[] strarray = str.split(" ");
		for (String string : strarray) {
			if(string.length()%2==0) {
				System.out.println("Even:-"+string);
			}else {
				System.out.println(string);
			}
		}
	}
	
	public void Evenoccuranceinword(String str)
	{
		
//		for (int i = 0; i < str.length(); i++) {
//			
//			if (str.charAt(i)%2==0) {
//				System.out.println(str.charAt(i));
//			}
//		}
		  char[] charArray = str.toCharArray();
		for (char ch : charArray) {
	        // Check if the character's ASCII value is even
	        if (ch % 2 == 0) {
	            System.out.println(ch);
	        }
	    }
	}
	
	
	
		public static void main(String[] args) {
		String str = "shivender";
		new EvenLength().Evenoccuranceinword(str);
	}

}
