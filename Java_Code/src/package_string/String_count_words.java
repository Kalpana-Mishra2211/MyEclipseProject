package package_string;
import java.util.Scanner;

public class String_count_words {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int count=0;
		System.out.println("Enter the String");
		String str = sc.nextLine();
		
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)==' '|| i==str.length()-1){
		   count++;
			}
		}
   System.out.println("total no of Words in String: "+count);


	}

}
