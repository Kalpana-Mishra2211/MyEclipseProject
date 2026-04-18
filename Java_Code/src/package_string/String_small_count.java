package package_string;

public class String_small_count {

	public static void main(String[] args) {
		String str="kalpana";
		int small_count=0 ,small=0,total=0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)==' '||i==str.length()-1) {
				if(small_count==total) {
					small++;
				}
				small_count=0;
				total=0;
				}
			else {
				total=total+1;
				if(str.charAt(i)>='a'&&str.charAt(i)<='z') {
					small_count++;
				}}
		}
System.out.print(small);
	}

}
