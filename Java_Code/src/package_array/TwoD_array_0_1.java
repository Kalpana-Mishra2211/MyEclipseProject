package package_array;
import java.util.Scanner;

public class TwoD_array_0_1 {

	public static void main(String[] args) {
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
					array[i][j]=0;
				}
			else {
			array[i][j]=1;}
				System.out.print(array[i][j]+" ");
			}
			System.out.println();	
		}

	}

}
