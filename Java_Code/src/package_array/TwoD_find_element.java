package package_array;
import java.util.*;
public class TwoD_find_element {
  
	public static void main(String[] arr) {
	Scanner sc =new Scanner(System.in);
	int array[][]=new int[3][3];
	System.out.println("Enter the key");
	int key = sc.nextInt();
	int ctr=0;
	System.out.println("Enter the elements");
	for(int i=0;i<array.length;i++) {
		for(int j=0;j<array[i].length;j++) {
			array[i][j]=sc.nextInt();
		}
	}
	
	for(int i=0;i<array.length;i++) {
		for(int j=0;j<array[i].length;j++) {
			if(array[i][j]==key) {
				ctr++;
				break;
				}
			}
}
	
	if(ctr==1) {	
		System.out.println("Found the key i"+key);
		}
	else {
		System.out.println(" Not Found the key "+key);
	
	}
}
	}
