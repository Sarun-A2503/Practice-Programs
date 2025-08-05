package stringprograms;

public class StringModify {
	public static String solve(String s, char k, char r) {
		char arr[] = s.toCharArray();
		String ans = "";
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == k)
				arr[i] = r;
                ans = ans + arr[i];
		}
		return ans;
	}

	public static void main(String[] args) {
		String s = "aabca";
		System.out.println(solve(s, 'a', 'm'));

	}
}
