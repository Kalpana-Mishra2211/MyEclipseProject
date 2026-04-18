package package_DSA;

import java.util.Arrays;

class Show{
	
	int fibo(int n) {
		int f=0;
		int s=1;
		int c=0;
		if(n<=1) {
		return n;
		}
		for(int i=2;i<=n;i++) {
        c=f+s;
	    f=s;
	    s=c;
		}
		return c;
	}

//	int fibona(int n,int[] arrlist) {
//		
//		if(n<=1) {
//			return n;
//		}
//		//System.out.print("calling "+n);
//		if(arrlist[n]!=-1) {
//			return arrlist[n];
//			}
//		System.out.println("calling "+n);
//		arrlist[n] =fibona(n-1       )+fibona(n-2,arrlist);
//		
//		return arrlist[n];
//	
//	}
//	
//	int fibona(int n) {
//
//		if(n<=1) {
//			return n;
//		}
//		System.out.println("calling "+n);
//		return fibona(n-1)+fibona(n-2);
//		
//	
//	
//	}
}

public class Fibo {
public static void main(String[] arr) {
	Show show = new Show();
	System.out.print(show.fibo(5));

//	int[] arrlist =new int[6];
//	int n=5;
//	Arrays.fill(arrlist, -1);
//System.out.print(show.fibona(n));
//System.out.println();
//System.out.print(show.fibona(n,arrlist));

		//show.fibona(n,arrlist);
	
	
}
}
