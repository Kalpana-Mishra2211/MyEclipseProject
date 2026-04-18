import java.util.Scanner;
public class Count {
	public static void main(String[] arr) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the table no");
		int t =  sc.nextInt();
		System.out.println("Enter the number");
		int n =  sc.nextInt();
		int i ,table;
		for(i=1;i<=n;i++) {
			table=t*i;
		System.out.println("table :"+t+"*"+i+"="+table);
		}
	}
}
