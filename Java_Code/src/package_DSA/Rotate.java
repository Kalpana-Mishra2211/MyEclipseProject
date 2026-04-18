package package_DSA;

class Rotate_reverse{
  public static void rotate_1(int arr[],int start,int end) {
	  int temp;
	  while(start<end) {
		  temp=arr[start];
		  arr[start]=arr[end];
		  arr[end]=temp;
		  start++;
		  end--;	  }
  }

public void rotate_2(int arr[],int k) {
	k%=arr.length;
	rotate_1(arr ,0,k-1);
	rotate_1(arr,k,arr.length-1);
	rotate_1(arr,0,arr.length-1);	
	for(int i=0;i<arr.length;i++) {
		System.out.print(arr[i]+" ");
	}
}
}

public class Rotate {

	public static void main(String[] args) {
		int arr[]= {10,20,30,40,50};
		int k=7;
		Rotate_reverse obj = new Rotate_reverse();
		obj.rotate_2(arr,k);;
		
		

	}

}
