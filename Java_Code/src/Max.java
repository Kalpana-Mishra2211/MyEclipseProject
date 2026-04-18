
public class Max {
	public static void main(String[] arr) {
		int a[]= {2,4,8,9};
		int max=a[0],min=a[0];
		for(int i=0;i<a.length;i++) {
		if(a[i]>max) {
			max=a[i];
		}		
		else {
			if(a[i]<min) {
				min=a[i];
			}
		}
		}
		System.out.println(max);
		System.out.print(min);
	}

}
