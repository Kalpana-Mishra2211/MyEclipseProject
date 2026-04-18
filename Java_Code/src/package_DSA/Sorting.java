package package_DSA;

class Count_Sorting{
	 public static int maxx(int arr[]) {
		 int max=arr[0];
		 for(int i=0;i<arr.length;i++) {
			 if(arr[i]>max) {
				 max=arr[i];
			 }
		 }
		 return max;
	 }
	public void sort(int arr[]) {
		int Max=maxx(arr);
		int count[]=new int[Max+1];
		for(int i=0;i<arr.length;i++) {
			count[arr[i]]++;
		}
		for(int i=1;i<count.length;i++) {
			count[i]=count[i]+count[i-1];
		}
		int b[]=new int[arr.length];
		for(int i=arr.length-1;i>=0;i--) {
			b[--count[arr[i]]]=arr[i];
		}
		for(int i=0;i<arr.length;i++) {
			arr[i]=b[i];
			System.out.print(arr[i]+" ");
			
		}
		}
	
}

public class Sorting {

	public static void main(String[] args) {
		int arr[]= {2,0,1,9,4,7,3,9};
		Count_Sorting ob = new 	Count_Sorting();
		ob.sort(arr);
	

	}

}
