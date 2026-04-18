
class vehicle{
	
	private String name;
	private int model;
	
	 public vehicle(String name ,int model){
		this.name=name;
		this.model=model;
		System.out.println("VEHICLE");
	}
	public void start() {
		System.out.println(name+" "+model+"Start with button");
	}
	public void run() {
		System.out.println(name+"Run");
	}
	public void stop() {
		System.out.println("Stop");
	}

	public String getName() {
      return name;
	}
	public int getModel() {
		return model;
	}
}

class Nano extends vehicle
{
	
	Nano(String name ,int model){
		super(name,model);
		System.out.println("NANO");
	}
	
	public void start2() {
		System.out.println(getName()+ ""+getModel()+"Start with key");
	}
	public void device() {
		System.out.println(getName()+"FM radio");
	}
}

class Audi extends Nano{
	
	Audi(String name,int model){
		super(name,model);
		System.out.println("AUDI");
	}
	
	
	public void device() {
		System.out.println(getModel()+" "+"FM radio , Bluetooth");
	}
}


public class Overriding {

	public static void main(String[] args) {
		 
		vehicle v1 = new vehicle("vehicle",2024);
		v1.start();
		v1.run();
		v1.stop();
		System.out.println();

		Nano v = new Nano("Nano",2022);
		v.start();
		v.run();
		v.device();
		v.stop();
		System.out.println();


		Audi v2 = new Audi("Audi",2021);
		v2.start();
		v2.run();
		v2.device();
		v2.stop();

	}

}
