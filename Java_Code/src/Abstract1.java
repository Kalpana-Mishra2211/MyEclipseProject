
abstract class bike{
	
	abstract public void start();
	abstract public void run();
	abstract public void speed();
	abstract public void breaking();
	abstract public void horn();
	abstract public void stop();
}

class splender extends bike{

	public void start() {
		System.out.println("splender.start()");
	}
	 public void run() {
	System.out.println("splender.run()");	
	}
	 public void speed() {
		 System.out.println("splender.speed()");
		
	}
	 public void breaking() {
		 System.out.println("splender.breaking()");
		
	}
	 public void horn() {
		System.out.println("splender.horn()");
	}

	public void average() {
		System.out.println("splender.average()");
	}
	
	public void stop() {
		System.out.println("splender.stop()");
	}
}

	class R15 extends bike{
		
		
		public void start() {
			System.out.println("R15.start()");
		}
		 public void run() {
		System.out.println("R15.run()");	
		}
		 public void speed() {
			 System.out.println("R15.speed()");
			
		}
		 public void breaking() {
			 System.out.println("R15.breaking()");
			
		}
		 public void horn() {
			System.out.println("R15.horn()");
		}
	
		 public void self() {
			 System.out.println("R15.self()");
		 }
		 
		 public void gps() {
			 System.out.println("R15.gps()");
		 }
		 
		public void bluethooth() {
			System.out.println("R15.bluethooth()");
		}
		 
		public void stop() {
			System.out.println("R15.stop()");
		}
	}
	
public class Abstract1 {


	public static void main(String[] args) {
	
		splender s1 = new splender();
		s1.start();
		s1.run();
		s1.speed();
		s1.breaking();
		s1.horn();
		s1.average();
		s1.stop();
		System.out.println();
		
		
		R15 r = new R15();
		

		r.start();
		r.run();
		r.speed();
		r.breaking();
		r.horn();
		r.gps();
		r.bluethooth();
		r.stop();

		
	}

}
