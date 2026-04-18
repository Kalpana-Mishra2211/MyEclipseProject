import java.util.Scanner;
public class Calculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Operator");
		char ch = sc.next().charAt(0);
		System.out.print("Enter the Number:");
		int a = sc.nextInt();
		int b = sc.nextInt();
		switch(ch) {
		case '+':
		    System.out.println(a+b);
		    break;
		case '-':
		    System.out.println(a-b);
		    break;
		case '*':
		    System.out.println(a*b);
		    break;
		case '/':
		    System.out.println(a/b);
		    break;
		case '%':
		    System.out.println(a%b);
		    break;
		default:
			System.out.println("Invalid Entry");
		}

	}

}
