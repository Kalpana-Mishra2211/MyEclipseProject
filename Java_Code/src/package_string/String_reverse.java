package package_string;

public class String_reverse {

	public static void main(String[] args) {
		int total=0;
	String str="Animal are very cute";
	for(int i=str.length()-1;i>=0;i--)
	{
		total=total+1;
		if(str.charAt(i)==' ') {
			for(int j=i+1;j<i+total;j++) {
				System.out.print(str.charAt(j));
				}
				System.out.print(str.charAt(i));
				total=0;
            }
		else if(i==0) {
			for(int j=i;j<i+total;j++) {
				System.out.print(str.charAt(j));
				}
		}
	}

}
}