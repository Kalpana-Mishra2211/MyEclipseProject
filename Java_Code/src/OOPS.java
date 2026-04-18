
class Animal {

	void run() {
		System.out.println("Run");
	}

	void sleep() {
		System.out.println("sleep");
	}
}

class Dog extends Animal {
	void bark() {
		System.out.println("bark");
	}
}

class Puppy extends Dog {
	void puppy() {
		System.out.println("puppy");

	}
}

class Tiger extends Animal {
	void tiger() {
		System.out.println("king");
	}

}

class Cub extends Tiger {

	void cub() {
		System.out.println("cub");
	}
}

public class OOPS {
	public static void main(String[] arr) {
		Puppy p = new Puppy();
		p.run();
		p.sleep();
		p.bark();
		p.puppy();	
		System.out.println();	
		Cub c = new Cub();
		c.run();
		c.sleep();
		c.tiger();
		c.cub();
	}
}
