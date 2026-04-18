package package_array;
import java.util.Scanner;

public class TwoD_add_even_odd {
	public static void main(String[] args) {
		int even_sum=0 ,odd_sum=0; 
		Scanner sc=new Scanner(System.in);
		int array[][]=new int[3][3];
		
		System.out.println("Enter the elements");
		for(int i=0;i<array.length;i++) {
			for(int j=0;j<array[i].length;j++) {
			array[i][j]=sc.nextInt();
				}}
	           
		System.out.println("2D Array");
		for(int i=0;i<array.length;i++) {
			for(int j=0;j<array[i].length;j++) {
				if(array[i][j]%2==0) {
					even_sum=even_sum+array[i][j];
				}
			else {
				odd_sum=odd_sum+array[i][j];}
			
			}}
	System.out.println("Even "+even_sum);
	System.out.println("Odd "+odd_sum);
		}
}
