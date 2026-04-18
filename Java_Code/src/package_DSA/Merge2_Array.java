package package_DSA;
public class Merge2_Array {

	public static void main(String[] args) {
   
	int arr1[]= {1,3,4,5,6,7,8,0,0,0,0};
	int arr2[]= {1,2,3,9};
	int j=0;	
	
	for(int i=0;i<arr1.length;i++) {
		if(arr1[i]==0) {
			arr1[i]=arr2[j];
			j++;
		}
	
}
	for(int i=0;i<arr1.length;i++) {
		for(int k=i+1;k<arr1.length;k++) {
		if(arr1[i]>arr1[k]){
		   int temp=arr1[i];
			arr1[i]=arr1[k];
			arr1[k]=temp;	
		}}
		System.out.print(arr1[i]+" ");

}
	
	
}}