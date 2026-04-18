package package_array;
import java.util.Scanner;

public class Array_mul {

	public static void main(String[] args) {
		int even_count=0 ,odd_count=0; 
		int array[]=new int[8];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the elements");
		for(int i=0;i<array.length;i++) {
		array[i]=sc.nextInt();
		}
		System.out.println("Odd Even Count");
		for(int i=0;i<array.length;i++) {
			if(array[i]%2==0) {
				even_count++;
			}
			else
				{
				odd_count++;
				}
			}
	System.out.println("Even "+even_count);
	System.out.println("Odd "+odd_count);
		}
}

