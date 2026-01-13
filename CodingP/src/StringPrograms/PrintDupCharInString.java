package StringPrograms;

public class PrintDupCharInString {

	public static void main(String[] args) {
		String str="mmruddulla";
		char[] arr = str.toCharArray();
		int len = arr.length;
		for(int i=0; i<len; i++) {
			for(int j=i+1; j<len; j++) {
				if(arr[i]==arr[j]) {
					System.out.print(arr[j]);
				}
			}
		}

	}

}
