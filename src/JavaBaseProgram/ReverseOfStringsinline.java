package JavaBaseProgram;

public class ReverseOfStringsinline {

	public static void main(String[] args) {
		String str = "my name is shivender singh";
		StringBuilder strbuild = new StringBuilder();

		for (int i = 0; i < str.length(); i++) {
			System.out.print(str.charAt(i));
			strbuild.append(str.charAt(i));

		}
		System.out.println();

		System.out.print(strbuild.reverse());
		System.out.println();

	}

}
