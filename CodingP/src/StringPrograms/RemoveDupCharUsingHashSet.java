package StringPrograms;

import java.util.LinkedHashSet;

public class RemoveDupCharUsingHashSet {

	public static void main(String[] args) {
		String str = "Mrudulaa";
		char[] m = str.toCharArray();
		LinkedHashSet<Character> set = new LinkedHashSet<>();
		for(Character c:str.toCharArray()) {
			set.add(c);
			
		}
		
		StringBuilder result = new StringBuilder();
		result.append(set);
		for(char r: set) {
			result.append(r);
		}
		System.out.println(result);

	}
	
	
	
	
	

}
