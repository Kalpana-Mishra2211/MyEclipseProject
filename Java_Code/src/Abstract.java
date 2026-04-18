
abstract class TV{
	abstract public void On();
	abstract public void Channel();
	abstract public void Volume();
	abstract public void OOf();
		
	}

class Samsung extends TV
{
	public void On(){
		System.out.println("Samsung TV On with Remote");
	}
	
	public void Channel(){
		System.out.println("Samsung Channel change with Remote");
	}
	public void Volume(){
		System.out.println("Samsung Volume max and min with Remote");
	}
	public void OOf(){
		System.out.println("Samsung TV OOf with Remote");
	}
}

class LG extends TV
{
	public void On(){
		System.out.println("LG TV On with Remote");
	}
	public void Channel(){
		System.out.println("LG Channel change with Remote");
	}
	public void Volume(){
		System.out.println("LG Volume max and min with Remote");
	}
	public void OOf(){
		System.out.println("LG TV OOf with Remote");
	}
	public void SmartTV(){
		System.out.println("LG Smart TV");
	}
}


public class Abstract {

	public static void main(String[] args) {
	Samsung s = new Samsung();
	s.On();
	s.Channel();
	s.Volume();
	s.OOf();

	System.out.println();
	
	LG l = new LG();
	l.On();
	l.Channel();
	l.Volume();
	l.SmartTV();
	l.OOf();

	}

}
