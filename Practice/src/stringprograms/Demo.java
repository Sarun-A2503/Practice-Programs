package stringprograms;

public class Demo {
	public static void main(String[] args) {
		String s = "sarun@#anbaz5hagan7 *^$ gth ";
		String res = "";
		char arr[] = s.toCharArray();
		int num = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == ' ') {
				continue;
			}
			if (arr[i] >= 'a' && arr[i] <= 'z') {
				res = res + arr[i];
				String revres="";
				char rev[] = res.toCharArray();
				for (int j = rev.length - 1; j >= 0; j--) {
					revres = revres + res.charAt(j);
				}
			}
			if (arr[i] >= '0' && arr[i] <= '9')
				num = num + (arr[i] - 48);

		}
		
		System.out.println("remove special charcters:" + res);
		System.out.println("count only digits:" + num);
	}
}
