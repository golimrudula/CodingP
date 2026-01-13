package StringPrograms;

import java.util.HashSet;

public class RemoveDupCharaInString {

	public static void main(String[] args) {
		String str ="MMruddulaa";
		String[] str2 = str.split("");
		int n=str.length();
		for(int i=0; i<n; i++) {
		for(int j=i+1; j<n; j++) {
			if(str2[i]!=str2[j]) {
				System.out.print(str2[i]);
			}
		
				}
				
			}
		}

	}

