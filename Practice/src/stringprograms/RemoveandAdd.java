package stringprograms;

public class RemoveandAdd {
	public static void main(String[] args) {
		String s = "sy2st5em7";

//		String res = "";
//
//		char arr[] = s.toCharArray();
//
//		for (int i = 0; i < arr.length; i++) {
//			if (arr[i] >= 'a' && arr[i] <= 'z') {
//               res = res + arr[i];
//			}
//		}
//		System.out.println("Removed integer string:"+res);

		char arr[] = s.toCharArray();

		int num = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] >= '0' && arr[i] <= '9') {
               num = num + (arr[i]-48);
			}
		}
		System.out.println("add the integer values in a string:" +num);
	}

}
