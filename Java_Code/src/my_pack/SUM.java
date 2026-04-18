package my_pack;

public class SUM {

	public static void main(String[] args) {
		int n=105,d,s=0,m;
		if(n%2==0) {
			int e=2;
		
			 d=n/e;
			 s=n-d;
			 m=s-2;
			if(s==m || m==e ||e==s || s<0 || m<0) {
				System.out.print("0,0,0");
			}
			else {
				System.out.print(d+" "+m+" "+e);}
		}
		else {
			int e=3;
			 d=n/e;
			 s=n-d;
			 m=s-3;
			if(s==m || m==e ||e==s||s<0 || m<0) {
				System.out.print("0,0,0");
			}
			else {
				System.out.print(d+" "+m+" "+e);		}
		}

	}

}
