package String;

public class classdd {
	
	public boolean p(String str) {
		int startindex = 0;
		int lastindex = str.length() - 1;
		while (startindex < lastindex) {
			if (str.charAt(startindex) != str.charAt(lastindex)) {
				return false;
			}
			startindex++;
			lastindex--;
		}
		
		return true;
	}
	public String r(String str) {
		String rev ="";
		for (int i = str.length()-1; i >=0; i--) {
			rev = rev + String.valueOf(str.charAt(i));
		}
		return rev;
		
	}
	public static void main(String[] args) {
		String str = "Rohan";
		System.out.println(new classdd().r(str));
		
	}
}
