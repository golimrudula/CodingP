package StringPrograms;

public class ReverseString {

	public static void main(String[] args) {
		String str = "Mrudula";
		int n  = str.length();
		//System.out.println(n);
		for(int i=n-1; i>=0; i--) {
			System.out.print(str.charAt(i));
		}

	}

}
