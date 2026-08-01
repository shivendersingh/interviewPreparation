package String;

public class Replacingthecharacteratspecificindex {

	public String Replacethecharacter(String str,int index, char newChar){

		return str.substring(0, index) + newChar + str.substring(index + 1);
	}
	
	public String Replaceoldcharwiththenewcharacter(String str,char oldchar, char newChar){

		return str.replace(oldchar, newChar);
	}
	public static void main(String[] args) {
		System.out.println(new Replacingthecharacteratspecificindex().Replaceoldcharwiththenewcharacter("pawar", 'a', 'p'));
				
		System.out.println("rohan".indexOf('a', 0));
			
	} 
}
