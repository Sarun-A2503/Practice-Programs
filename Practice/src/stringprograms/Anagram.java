package stringprograms;

public class Anagram {
	public static void main(String[] args) {
		String str = "Listen";
		String str1 = "silenT";

		String upd = str.toLowerCase();
		String upd1 = str1.toLowerCase();
		if (upd.length() != upd1.length()) {
			System.out.println("not anagrams");
		} else {
			char a[] = upd.toCharArray();
			char b[] = upd1.toCharArray();

			boolean visited[] = new boolean[b.length];

			boolean isAnagram = true;

			for (int i = 0; i < a.length; i++) {
				boolean found = false;

				for (int j = 0; j < b.length; j++) {
					if (a[i] == a[j] && !visited[j]) {
						visited[j] = true; // mark as matched
						found = true;
						break;
					}
				}
				if (!found) {
					isAnagram = false;
					break;
				}
			}

			if (isAnagram) {
				System.out.println("Anagrams");
			} else {
				System.out.println("Not Anagrams");
			}

		}
	}
}
