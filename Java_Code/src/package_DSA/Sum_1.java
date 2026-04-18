package package_DSA;

class Index{
	
	public String print_index(int arr[],int target) {
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]+arr[j]==target) {
					//System.out.print(i+" "+j);
					return "["+i+" "+j+"]";
				}
				}
			
		}
		return "null";
	}
	
	public int profit(int arr[],int count) {
		int min=arr[0];		
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<min) {
		   System.out.println(i);
			min=arr[i];
			count=i;
			}
			
			}
	
		int max=arr[count];
		for(int i=count+1;i<arr.length;i++) {
			//System.out.println(i);
			//System.out.println(max);
			if(arr[i]>max) {
			   max=arr[i];
				}
			}
		
		System.out.println("Min "+min);
		System.out.println("Max "+max);
		 return max-min ;
		}
	
}

public class Sum_1 {

	public static void main(String[] args) {
		int arr[]= {11,3,4,5,9,22,99,1,15,44,55,21};
		int target=7 ,count=0;
		Index obj = new Index();
		//obj.print_index(arr,target);
		int r=obj.profit(arr,count);
		System.out.print(r);

	}

}
