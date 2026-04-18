
public class Reverse_String {

	public static void main(String[] args) {
		String str = "rahul raghav" ;
		//int word=0;
	for(int i=str.length()-1;i>=0;i--) {
		if(str.charAt(i)==' '||i==0) {
			//word++;
			for(int j=i+1;j<str.length();j++){
			System.out.print(str.charAt(j));
				}}
		//System.out.print(str2);
	}

	}

}
