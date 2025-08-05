package stringprograms;

public class StringMultiply {

	public static void main(String[] args) {
		String s = "abcd";
		char arr[] = s.toCharArray();
		for (int i = 0; i <arr.length; i++) {
			String res="";
			for (int j = i; j <arr.length; j++) {
				res = res + arr[j];
				System.out.print(res+" ");
			}
			System.out.println();
		}
	}

}
