package package_array;

public class Array_prog {

	public static void main(String[] args) {
		int arr[]= {2,2,3,4,4,5,5,5,3};
		int temp[]=new int[9];
		for(int i=0;i<arr.length;i++){
			if(temp[arr[i]]==1) {
			System.out.println("Duplicate:"+arr[i]+" ");
		}
			
				++temp[arr[i]];
			
		}
		for(int i=0;i<arr.length;i++){
				System.out.println("occurence:"+i+" "+temp[i]);
			
		}

	}

}
