package package_DSA;
class Sorted{
	public void sort(int array[]){
		for(int i=0; i<array.length;i++) {
			for(int j=0; j<array.length-1-i;j++) {
				if(array[j]>array[j+1]) {
					int t=array[j];
					array[j]=array[j+1];
					array[j+1]=t;
				
				}
			}
		}
	}
	
	public void print(int array[]) {
		for(int i=0; i<array.length;i++) {
			System.out.print(array[i]);
		}
	}
	
}

public class BubbleSort {
public static void main(String arr[]) {
	int array[]= {8,4,4,8,9,1};
	Sorted s = new Sorted();
	s.sort(array);
	s.print(array);
	
	
}
}
