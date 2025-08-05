package stringprograms;

public class Pangram {

	public static void main(String[] args) {
		String s = "the quick brown fox jumps over the lazy dog";
		s = s.toLowerCase();

		boolean alphabet[] = new boolean[26];

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch >= 'a' && ch <= 'z') {
               alphabet[ch-'a'] = true;
			}
		}
		boolean isPangram = true;
		
		for (int i = 0; i < 26; i++) {
			if(!alphabet[i]) {
				isPangram = false;
				break;
			}
		}
		if(isPangram) {
			System.out.println("pangram");
		}else {
			System.out.println("not a pangram");
		}

	}

}
