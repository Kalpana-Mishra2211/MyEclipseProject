package package_DSA;
class Array3{
	void arr2(int arr[]) {
		for(int i=0;i<arr.length;i++) {
			int j=arr[1];
			if(arr[i]>arr[j+1]) {
				System.out.print(arr[i]);
			}
			j++;
		}
	}
}


public class Arr_1 {

	public static void main(String[] args) {
    int arr[]= {2,3,1,5,6,7,6};
    Array3 obj=new Array3();
    obj.arr2(arr);
	}

}
