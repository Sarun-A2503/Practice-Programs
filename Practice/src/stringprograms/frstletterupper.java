package stringprograms;

public class frstletterupper {
	public static void main(String[] args) {
		String s ="the boy came from chennai";
		
		String res[] = s.split(" ");
		
		StringBuilder temp =new StringBuilder();
		
//		boolean capitalize = true;
//		
//		for (int i = 0; i < a.length; i++) {
//			if(a[i]==' ') {
//				capitalize = true;
//			}else {
//				if(capitalize && a[i]>='a' && a[i] <='z') {
//					a[i] = (char)(a[i]-32);
//					capitalize=false;
//				}else {
//					capitalize = false;
//				}
//			}
//		}
//		for (int i = 0; i < a.length; i++) {
//			System.out.print(a[i]);
//		}
		

		for (int i = 0; i < res.length; i++) {
			for (int j = 0; j < res[i].length(); j++) {
				if(j==0) {
					char ch=res[i].charAt(j);
					ch=(char)(ch-32);
					temp.append(ch);
			}
				else {
					temp.append(res[i].charAt(j));}
				}
			temp.append(" ");
		}
		System.out.println(temp);
       
	}
}
