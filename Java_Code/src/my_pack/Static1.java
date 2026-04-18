package my_pack;


class Demo{
	private static int y;

	static void fun1() {
		 y=2233;
	 }
	void fun2(int y) {
		 this.y=y;
	 }
	 void print() {
		 System.out.print(y);
	 }
}

class Demo2 extends Demo {
	
}

public class Static1 {

	public static void main(String[] args) {
	//System.out.print("hello");
		Demo obj=new Demo();
		Demo obj2=new Demo();
		Demo.fun1();
	//obj.fun1(22);
	//obj.fun2(221);
	obj.print();
	obj2.fun2(66);
	obj2.print();
	
	Demo2 d =new Demo2();
	d.fun1();
	obj.print();
	}

}
