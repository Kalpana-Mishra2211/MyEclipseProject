package package_DSA;
 
class Search2{
	int binarySearch(int arr[],int key,int str,int last){
		if(str>last) {
			return -1;
		}
		int mid=(last+str)/2;
		 if(arr[mid]==key) {
			 return mid;
		 }
		 else if(arr[mid]>key) {
			 return binarySearch(arr,key,str,mid-1);
		 }
		 else {
			 return binarySearch(arr,key,mid+1,last);
		 }
		
	}
}


public class SearchByRecursion {

	public static void main(String[] args) {
		int arr[]= {11,22,34,55,77,88};
		int key=55 ,str=0,last=arr.length-1;
		Search2 obj = new Search2();
		int res=obj.binarySearch(arr, key,str,last);
		System.out.print("Key value is:"+res);

	}

}
