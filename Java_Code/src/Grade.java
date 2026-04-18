import java.util.Scanner;

public class Grade {
public static void main(String[] arr) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the marks:");
	int marks = sc.nextInt();
	if(marks>=90 && marks<=100) {
		System.out.println("A+ Grade:" +marks);
	}
	else if(marks>=70 && marks<=89){
		System.out.println("B+ Grade:" +marks);
    }
	else if(marks>=60 && marks<=69){
		System.out.println("+ Grade:" +marks);
    }
	else if(marks>=33&& marks<=59){
		System.out.println("Just Pass:" +marks);
    }
	else if(marks>=0 && marks<=32){
		System.out.println("Fail:" +marks);
    }
	
	else {
		System.out.println("Invalid Entry:" +marks);
	}
	
}
}
