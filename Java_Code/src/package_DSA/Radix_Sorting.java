package package_DSA;

class Sort{
	public int maxx(int arr[]) {
		int max=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}}
		return max;}
	public static int maxdigit(int arr[],int p) {
		int maxdigit=(arr[0]/p)%10;
		for(int i=0;i<arr.length;i++) {
			if((arr[i]/p)%10>maxdigit) {
				maxdigit=arr[i];
			}}
		return maxdigit;}
	
	public void sort_radix(int arr[],int p, int max) {
		int maxdigit=maxdigit(arr,p);
		int count[]=new int[maxdigit];
		for(int i=0;i<arr.length;i++) {
			++count[(arr[i]/p)%10];
		}
		for(int i=1;i<count.length;i++) {
			count[i]=count[i]+count[i-1];
		}
		int b[]=new int[arr.length];
		for(int i=arr.length-1;i>=0;i--) {
			b[--count[(arr[i]/p)%10]]=arr[i];
		}
		for(int i=0;i<b.length;i++) {
			arr[i]=b[i];
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		
		
		
	}
}

public class Radix_Sorting {

	public static void main(String[] args) {
	int arr[]= {003,044,022,555,204,442,453,109};
	Sort ob = new Sort();
	int maxx=ob.maxx(arr);
	for(int p=1;maxx/p>0;p*=10) {
		ob.sort_radix(arr,p,maxx);
	}

	}

}
