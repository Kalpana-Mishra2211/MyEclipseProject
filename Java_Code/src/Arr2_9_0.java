
public class Arr2_9_0 {

	public static void main(String[] args) {
		int x=11;
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=4;j++) {
				if(i<j) {
					System.out.print(" ");
				}
				else {
					System.out.print(--x);
				}
			}

			System.out.println();
			
		}

	}

}
