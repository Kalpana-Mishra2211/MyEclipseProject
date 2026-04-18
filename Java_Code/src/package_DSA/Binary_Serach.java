package package_DSA;
import java.util.Scanner;

class Search{
	int binary_search(int arr[],int key) {
		int str=0;
	   int last=arr.length-1;
	
		
	for(int i=0;i<arr.length;i++) {
		int mid = (last+str)/2;
		if(arr[mid]==key) {
			return mid;
		}
		else if(arr[mid]>key){
			last=mid-1;
		}
		else {
			str=mid+1;
		}
		
	}		
		return -1;
	
	}
}

public class Binary_Serach {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int arr[]=new int[20];
		System.out.println("Enter the element");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter the key");
		int key = sc.nextInt();
		Search b =new Search();
		int res=b.binary_search(arr,key);
		System.out.print("index:"+res);
		
		

	}

}
