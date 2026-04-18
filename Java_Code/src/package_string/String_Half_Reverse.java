package package_string;

public class String_Half_Reverse {

	public static void main(String[] args) {
	String str ="This is the String Program";
	
	int total=0,s=0;
	for(int i=0;i<str.length();i++) {
		if(str.charAt(i)!=' ') {
			System.out.print(str.charAt(i));
		}
		else {
			System.out.print(str.charAt(i));
			break;
		}}
	
	for(int i=str.length()-1;i>=0;i--) {
		total=total+1;
		if(str.charAt(i)==' ') {
			for(int j=i+1;j<i+total;j++) {
				System.out.print(str.charAt(j));
			}
			System.out.print(str.charAt(i));
			total=0;
		}
	}

	}

}
