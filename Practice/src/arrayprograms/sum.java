package arrayprograms;

import java.util.Arrays;

public class sum {
	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 5 };
		int sum = 0;
		int mul = 1;
		for (int i = 0; i < a.length; i++) {
			if (i % 2 == 0) {
				sum = sum + a[i];
			} else {
				mul = mul * a[i];
			}
		}
		System.out.println("even number:"+sum);
		System.out.println("odd number:"+mul);
	}
}
