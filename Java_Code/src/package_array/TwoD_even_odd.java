package package_array;
import java.util.Scanner;

public class TwoD_even_odd {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int array[][]=new int[3][3];
		
		for(int i=0;i<array.length;i++) {
			for(int j=0;j<array.length;j++) {
				System.out.println("Enter the element ["+i+"] ["+j+"]");
				array[i][j]=sc.nextInt();
				}}
	           
		System.out.println("2D Array");
		for(int i=0;i<array.length;i++) {
			for(int j=0;j<array[i].length;j++) {
				if(array[i][j]%2==0) {
				System.out.println("even "+array[i][j]);
				}
			else {
			System.out.println("odd "+array[i][j]);
			}
			
			}
	}
}
	}
