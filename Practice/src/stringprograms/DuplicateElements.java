package stringprograms;

public class DuplicateElements {

	public static void main(String[] args) {
		String s = "helloh";
		
		char arr[] = s.toCharArray();
        boolean res[] = new boolean[arr.length];
		for (int i = 0; i < arr.length; i++) {
			if (res[i])
				continue;
			int count = 1;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					res[j] = true;
					count++;
				}
			}
			if (count > 1) {
				System.out.print("[" + arr[i] + "," + count + "]");
			}
		}
	}
}
