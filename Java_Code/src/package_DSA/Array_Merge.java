package package_DSA;

 class merge{
	 public void merge_array(int[] arr, int str, int mid, int end) {
		int temp[]=new int[end - str + 1];
		int str1=str;
		int str2=mid+1;
		int end1=mid;
		int end2=end;
		
		int i=0;
		 
		while(str1<=end1 && str2<=end2) {
			if(arr[str1]<arr[str2]) {
				temp[i++]=arr[str1];
				str1++;
			}
			else {
				temp[i++]=arr[str2];
				str2++;
			}
		}
		
		while(str1<=end1) {
			temp[i++]=arr[str1];
			str1++;
		}
		
		while(str2<=end2) {
			temp[i++]=arr[str2];
			str2++;
		}
		for ( int k = 0;k < temp.length; k++) {

				arr[k] = temp[k];

			}
			
		}
	 
		public void display(int arr[]) {
			for (int i = 0; i < arr.length; i++) {
				System.out.print(arr[i] + " ");
			}
		}
		
	public void merge_sort(int arr[],int str,int end) {
		
		 if(str>=end) {
			 return;
		 }
		 int mid= str +(end - str) / 2;
		merge_sort(arr,str,mid);
		merge_sort(arr,mid+1,end);
		merge_array(arr,str,mid,end);
	}

}

public class Array_Merge {

	public static void main(String[] args) {
		int arr[]= {22,3,1,44,2};
		int str=0; 
	    int end=arr.length-1;
	    
	    merge mr=new merge();
	    mr.merge_sort(arr,str,end);
	    mr.display(arr);

	}

}
