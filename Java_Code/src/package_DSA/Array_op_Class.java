package package_DSA;

public class Array_op_Class {
	public void drive() {
	Array_Methods ob = new Array_Methods();
  


}

class Array_Methods{
	
	public void main() {
		int size=6;
		int arr[]=new int[size];
	
		}
	
	//append
	public void append(int arr[], int index ,int data) {
		
	arr[index]=data;
		
	}
	 
	//insert
	public void insert(int arr[], int index ,int data) {
		
		for(int i=arr.length-1;i>index;i--) {
			arr[i]=arr[i-1];
		}
		
	arr[index]=data;}
	
	//update
	public void update(int arr[], int index ,int data) {
		arr[index]=data;
  }
	
	//delete
	public void delete(int arr[], int index ,int data) {
		
		for(int i=index+1;i<arr.length;i++) {
			arr[i-1]=arr[i];
		}
   }
	
	






}

}
