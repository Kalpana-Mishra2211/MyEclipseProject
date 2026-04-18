
public class Reverse {

	public static void main(String[] args) {
		int a=123345543;
		int rev=0;;
		for(int i=a;i>0;i/=10) {
			//a=a/10;
			int r=a%10;
			rev=rev*10+r;
			a=a/10;
		
		}
		System.out.println(rev);
		System.out.print("hello");
		
	}

}
