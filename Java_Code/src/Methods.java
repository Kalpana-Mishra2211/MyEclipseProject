
public class Methods {
	
	void Palr(int n ,int x) {
		int rev=0,rem=0,tem=n;
		for(int i=1;i<=x;i++){
			rem=n%10;
			rev=(rev*10)+rem;
			n=n/10;
			}
		System.out.println(rev);
		if(tem==rev){
			System.out.println("yes");
		}
		else {
			System.out.println("no");
		}
		}

	public static void main(String[] args) {
		Methods obj = new Methods();
		obj.Palr(12345,5);
	}

}
