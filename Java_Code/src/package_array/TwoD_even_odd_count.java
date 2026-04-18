package package_array;
import java.util.Scanner;

public class TwoD_even_odd_count {
	public static void main(String[] args) {
		int even=0,odd=0;
		Scanner sc= new Scanner(System.in);
		int array[][]=new int[3][3];
		
		for(int i=0;i<array.length;i++) {
			for(int j=0;j<array[i].length;j++) {
				System.out.println("Enter the element ["+i+"] ["+j+"]");
				array[i][j]=sc.nextInt();
				}}
	           
		System.out.println("2D Array");
		for(int i=0;i<array.length;i++) {
			for(int j=0;j<array[i].length;j++) {
				if(array[i][j]%2==0) {
				even++;
				}
			else {
			   odd++;}
			
			}}
		System.out.println("Total_Even "+even);
		System.out.println("Total_Odd "+odd);
}
}
