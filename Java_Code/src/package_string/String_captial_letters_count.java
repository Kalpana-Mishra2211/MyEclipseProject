package package_string;
import java.util.Scanner;

public class String_captial_letters_count {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int count=0;
		System.out.println("Enter the String");
		String str = sc.nextLine();
		
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)>='A'&&str.charAt(i)<='Z'){
		   count++;
			}
		}
   System.out.println("total Captial letters: "+count);

	}

}
