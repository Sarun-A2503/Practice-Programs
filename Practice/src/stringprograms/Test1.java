package stringprograms;

public class Test1 {
	public static void main(String[] args) {
		String s = "the quick brown";
		String res[] = s.split(" ");
		StringBuilder temp = new StringBuilder();
		for (int i = 0; i < res.length; i++) {
			for (int j = res[i].length()-1; j>=0; j--) {
			  	if(j==res[i].length()-1) {
			  		char ch = res[i].charAt(j);
			  		temp.append(ch);
			  	}else {
			  		temp.append(res[i].charAt(j));
			  	}
			}
			temp.append(" ");
		}
		System.out.println(temp);
	}

}
