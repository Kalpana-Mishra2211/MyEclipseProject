package package_string;

public class String_captial_count {

	public static void main(String[] args) {
		String str=" g DD HH";
		int capital_count=0 ,capital=0,total=0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(0)==' ') {
				total=0;
			}
			
			
			if(str.charAt(i)==' '||i==str.length()-1) {
				if(capital_count==total) {
					capital++;
				}
				capital_count=0;
				total=0;
				}
			else {
				total=total+1;
				
				if(str.charAt(i)>='A'&&str.charAt(i)<='Z') {
					capital_count++;
				}}
			System.out.println(i);
		}
System.out.println("word: "+capital);

	}

}
