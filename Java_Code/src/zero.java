class zero1{
	void move_zero(int arr[]) {
		int j=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0 && arr[j]==0) {
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
			}
			
			else{
				if(arr[j]!=0) {
					j++;
				}	}
				System.out.print(arr[i]);
		
	}
	
		
		} 
	
}


public class zero {

	public static void main(String[] args) {
	int arr[]= {3,4,0,2,6,0,8};
				
		zero1 obj = new zero1();
		obj.move_zero(arr);
		
		
	
	}

	}


