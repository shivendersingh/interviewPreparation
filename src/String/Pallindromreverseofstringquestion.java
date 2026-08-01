package String;

public class Pallindromreverseofstringquestion {

	public boolean palindromstring(String str){
		String checkpalindrom=str.toLowerCase();
		int start =0;
		int end=checkpalindrom.length()-1;
		while(start<end) {
			if (checkpalindrom.charAt(start)!= checkpalindrom.charAt(end)) {
				return false;
			}
			start++;
			end--;
		}
		return true;
	}
	
	public String reverseofastring(String str){
		StringBuilder reversal = null;
//		for (int i = str.length()-1; i>=0; i--) {
//		   rev= rev + str.charAt(i);
//		}
		StringBuilder rev = new StringBuilder(str);
		reversal  = rev.reverse();
		return reversal.toString();
	}
	public static void main(String[] args) {
		
	System.out.println(	new Pallindromreverseofstringquestion().reverseofastring("Rohanz"));
	System.out.println(new Pallindromreverseofstringquestion().palindromstring("Rohan"));
	System.out.println(new Pallindromreverseofstringquestion().palindromstring("121"));
	}
	
}
