package package_DSA;


class Insert{
	void insert(int arr[]) {
		for(int i=1;i<arr.length;i++) {
			int unsort=arr[i];
			int j=i-1;
			while(j>=0 && unsort<arr[j]) {
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=unsort;
			
		}
	}
	
	void display(int arr[]) {
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}
}

public class Insertion_Sort {

	public static void main(String[] args) {
		int arr[]= {11,18,1,24,10,9};
		Insert obj = new Insert();
		obj.insert(arr);
		obj.display(arr);

	}

}
