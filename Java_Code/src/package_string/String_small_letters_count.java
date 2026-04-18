package package_string;
import java.util.*;
public class String_small_letters_count {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int count=0;
		System.out.println("Enter the String");
		String str = sc.nextLine();
		
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)>='a'&&str.charAt(i)<='z'){
		   count++;
			}
		}
   System.out.println("total Small letters: "+count);
}
	}
