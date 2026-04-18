package package_string;

public class Str {

	public static void main(String[] args) {
	String str = "it is Even String Program";
	int total=0;
	 for(int i=0;i<str.length();i++) {
		 if(str.charAt(i)!=' ') {
			 total=total+1;
		 }
		 else {
			
			 if(total%2==0) {
			 for(int j=i-total;j<=i;j++) {
						 System.out.print(str.charAt(j));
				  }
			 }
			 total=0;
		 }
	 }

	}

}
