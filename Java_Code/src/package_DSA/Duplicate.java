package package_DSA;

public class Duplicate {

	public static void main(String[] args) {
		int arr[]= {44,1,2,3,4,55,34,22,1,2,3,33};
		int max=arr[0],secondmax=arr[0],thirdmax=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>secondmax&&arr[i]!=max) {
				secondmax=arr[i];
			}}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>thirdmax&&arr[i]!=secondmax&&arr[i]!=max) {
				thirdmax=arr[i];
			}
			}
		
		
		System.out.println(max);
		System.out.println(secondmax);
		System.out.println(thirdmax);
		

	}}


