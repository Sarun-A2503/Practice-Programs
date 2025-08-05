package stringprograms;

import java.util.Arrays;

public class StringCaseChangeReverse {
	public static void main(String[] args) {
		String s = "rdBmS";
		char a[] = s.toCharArray();
		int l = 0;
		int r = a.length - 1;

		while (l < r) {
			// Toggle case of a[l]
			if (a[l] >= 'A' && a[l] <= 'Z') {
				a[l] = (char) (a[l] + 32); // upper to lower
			} else if (a[l] >= 'a' && a[l] <= 'z') {
				a[l] = (char) (a[l] - 32); // lower to upper
			}
			if (a[r] >= 'A' && a[r] <= 'Z') {
				a[r] = (char) (a[r] + 32); // upper to lower
			} else if (a[r] >= 'a' && a[r] <= 'z') {
				a[r] = (char) (a[r] - 32); // lower to upper
			}

			// Swap characters
			char temp = a[l];
			a[l] = a[r];
			a[r] = temp;

			l++;
			r--;
		}
		if (l == r) {
			if (a[l] >= 'A' && a[l] <= 'Z') {
				a[l] = (char) (a[l] + 32);
			} else if (a[l] >= 'a' && a[l] <= 'z') {
				a[l] = (char) (a[l - 32]);
			}
		}
		System.out.println("Original String:" + s);
		String res = new String(a);
		System.out.println("Modified String is:" + res);
	}
}
