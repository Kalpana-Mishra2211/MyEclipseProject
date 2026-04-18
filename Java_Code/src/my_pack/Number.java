package my_pack;

public class Number {
	public static void main(String[] args) {
		int n=10;
		for(int i=4;i>0;i--) {
			if(i!=3) {
				for(int j=1;j<=i;j++) {
					System.out.print(n);
					n--;
					}
			}
				else if(i==3) {
					for(int j=1;j<=i;j++) {
						if(j==2) {
							System.out.print(n);
						}
						else if(i>j) {
							System.out.print(n-2);
						}
						else if(i==j) {
							System.out.print(n+2);
						}
						n--;
						}
					}
			
			System.out.println();
		}

	}

}
