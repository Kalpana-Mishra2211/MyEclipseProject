package my_pack;

public class Five_Star {

	public static void main(String[] args) {
		int n=4;
		for(int i=1;i<=5;i++) {
			if(i<=3) {
				
				for(int j=1;j<=2+i;j++) {
					if(i==3&&j==2) {
						System.out.print("#");
					}
					else if(i==3&&j==4) {
						System.out.print("#");
					}
					else if(i==3&&j==3) {
						System.out.print("@");
					}
					else if(j>=4-i) {
						System.out.print("*");}
					else {System.out.print(" ");}
				}}
				
				
				if(i>3) {
					
				for(int j=1;j<=n;j++) {
					if(j>=i-2) {
						System.out.print("*");
					}
					else {System.out.print(" ");}
					}
				--n;
				}
		
			System.out.println();
		}
		
		
	}

}
