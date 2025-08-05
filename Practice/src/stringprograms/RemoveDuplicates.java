package stringprograms;

public class RemoveDuplicates {
	public static void main(String[] args) {
		String s = "Developer";
		char arr[] = s.toCharArray();
		StringBuilder unique = new StringBuilder();
		boolean seen[] = new boolean[127];

		for (int i = 0; i < arr.length; i++) {
			if (!seen[arr[i]]) {
				unique.append(arr[i]);
				seen[arr[i]] = true;
			}
		}
		System.out.println(unique.toString());

	}

}


