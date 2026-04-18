package package_array;
import java.util.Scanner;
public class Array_input {

	public static void main(String[] arr){
		int array[]=new int[15];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the array");
		for(int i=0;i<array.length;i++) {
		array[i]=sc.nextInt();
		}
		System.out.println("Display the array");
		for(int i=0;i<array.length;i++) {
			System.out.println(array[i]);
		}
	}
}
