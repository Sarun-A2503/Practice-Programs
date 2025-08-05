package stringprograms;

import java.util.Arrays;

public class ReverseStringWttChangingSpecialChar {
	public static void main(String[] args) {
		String s = "!san@jai&";
		
		char arr[] = s.toCharArray();

		int left = 0;
		int right = s.length()-1;
		
		while(left<right) {
			if(!Character.isLetterOrDigit(arr[left])) {
				left++;
			}else if(!Character.isLetterOrDigit(arr[right])) {
				right--;
			}else {
				char temp = arr[left];
				arr[left] = arr[right];
				arr[right] = temp;
				left++;
				right--;
				
			}
		}
		String str = new String(arr);
		System.out.println(str);
	}

}
