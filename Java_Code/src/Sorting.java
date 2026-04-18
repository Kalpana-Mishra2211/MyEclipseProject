import java.util.Scanner;

public class Sorting {

	public static void main(String[] args) {
		int temp,j;
		int array[]=new int[8];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the elements");
		for(int i=0;i<8;i++) {
		array[i]=sc.nextInt();
		}
		System.out.println("Sorted Array");
		for (int i=0;i<8;i++) {
			for(j=i+1;j<8;j++) {
			if(array[i]>array[j]) {
				temp=array[i];
				array[i]=array[j];
				array[j]=temp;
				}
			}
			System.out.println(array[i]);
		}
		

	}

}
