package stringprograms;

public class StringEachWordReverse {
	public static void main(String[] args) {
		String s = "the boy came from chennai";
		String word = "";
		String revsentence = "";

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch != ' ') {
				word = ch + word;

			}else {
				revsentence = revsentence + word + " ";
				word="";
			}
		}
		revsentence = revsentence + word;
		
		System.out.println(revsentence);

	}
}
