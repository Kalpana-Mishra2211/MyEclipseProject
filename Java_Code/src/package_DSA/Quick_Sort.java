package package_DSA;


class Quick{
	public int partition(int[] arr, int str, int end) {
		int pivot = arr[str];
		int i=end+1;
		for(int j=end;j>str;j--) {
			if(arr[j]>pivot) {
				i--;
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
			}
		}
		i--;
		int temp=arr[i];
		arr[i]=arr[str];
		arr[str]=temp;
		return i;
	}
	public void Quick_sort_1(int arr[],int str,int end) {
		if(str<end) {
			int pivotIndex = partition(arr,str,end);
			Quick_sort_1(arr,str,pivotIndex-1);
			Quick_sort_1(arr,pivotIndex+1,end);
		}
	}
	 public void display(int arr[]) {
		 for(int i=0;i<arr.length;i++) {
			 System.out.print(arr[i]+" ");
		 }
	 }

}

public class Quick_Sort {

	public static void main(String[] args) {
	int arr[]= {9,22,8,2,15,77,1};
	int str=0,end=arr.length-1;
	
	Quick qc =new Quick();
	System.out.println("Before Sorting");
	qc.display(arr);
	System.out.println();
	qc.Quick_sort_1(arr,str,end);
	System.out.println("After Sorting");
	qc.display(arr);

	}

	

}
