package stringprograms;

import java.util.Arrays;

public class ReverseString {
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		String s = "santhosh";
	
		
//		method 1:
//		String rev = "";
//		for (int i = s.length() - 1; i >= 0; i--) {
//             rev = rev + s.charAt(i);
//		}
//		System.out.println("Reversed String: "+rev);
//        if (s.equals(rev)) {
//        	System.out.println("Palindrome");
//        }
//        else {
//        	System.out.println("Not a Palindrome");
//        }
//		method 2:
//		char a[] = s.toCharArray();
//		int left = 0;
//		int right = a.length-1;
//
//		while(left< right) {
//               char temp = a[left];
//               a[left] = a[right];
//               a[right] = temp;
//               left++;
//               right--;    
//		}
//		String res = new String(a);
//		System.out.println(res);
//		System.out.println(Arrays.toString(a));

		
//	    method 3:	
//		char a[] = s.toCharArray();
//		char res[] = new char[a.length];
//		int l = s.length() - 1;
//
//		for (int i = 0; i < a.length; i++) {
//               res[l] = a[i];
//               l--;       
//		}
////		System.out.println(Arrays.toString(res));
//		String str = new String(res);
//		System.out.println(str);
		
//		method:4
		
//		char arr[] = s.toCharArray();
//		
//		for(int i = s.length()-1;i>=0;i--) {
//			System.out.print(arr[i]);
//		}
		String rev = "";
          for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			rev = ch + rev;
			
		}
          System.out.println(rev);
	}

}
