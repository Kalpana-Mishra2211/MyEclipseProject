
public class Arr9_0 {

	public static void main(String[] args) {
		int x=5,t=0,p=0;
	for(int i=9;i>=0;i=i-(--x)) {
		for(int j=i+t;j>=i-(3-p);j--) {
			if(j>i) {
				System.out.print(" ");			
				}
			else {
				System.out.print(j);
			}
		}
		t++;
		p++;
		System.out.println();
	}
	}

}
