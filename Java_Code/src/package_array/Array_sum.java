package package_array;
import java.util.Scanner;

public class Array_sum {

	public static void main(String[] args) {
		int sum=0;
		int array[]=new int[8];
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the array");
		for(int i=0;i<array.length;i++) {
		array[i]=sc.nextInt();
		}
		System.out.println("Sum of the array");
		for(int i=0;i<array.length;i++) {
			sum=sum+array[i];
		}
		System.out.println(sum);
		}

}
