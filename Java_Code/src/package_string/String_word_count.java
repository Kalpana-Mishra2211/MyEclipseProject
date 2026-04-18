package package_string;

public class String_word_count { 

	public static void main(String[] args) {
		String str="kalpana Mishra";
		int proper_count=0,proper=0,total=0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)==' '||i==str.length()-1) {
			   
				if(proper_count==total) {
					proper++;
				}
				proper_count=0;
				total=0;
				}
			
		
		else {
			total=total+1;
		               if(total==1) {
					if(str.charAt(i)>='A'&&str.charAt(i)<='Z') {	
				proper_count++;
				
			}}
		               else if(total!=1) {
		            	   
							if(str.charAt(i)>='a'&&str.charAt(i)<='z') {
						proper_count++;
						
						
					}}
				
		}
}
	System.out.print(proper);	
	}

}
