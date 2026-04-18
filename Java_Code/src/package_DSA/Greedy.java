package package_DSA;
import java.util.*;



	
	  class Node1{
		int starting;
		int finishing;
		
		Node1(int starting , int finishing){
			this.starting=starting;
			this.finishing=finishing;
		}
	  }
	  
	  
		class Activity{
			ArrayList<Node1> act = new ArrayList<>(11);
			int size=11;
			public void add(int starting,int finishing) {
				
		
				act.add(new Node1(starting,finishing));
				
				
			}
				
			public void selection( ) {
				int finish=0;
				boolean str=false;
				
			
					for(Node1 n1:act ) {
						
					   if(str==false) {
						   System.out.print("("+n1.starting+ " , " + n1.finishing+")");
						   str=true;
							finish=n1.finishing;
					   }
						
					   else if((finish+1)==(n1.starting)) {
							System.out.print("("+n1.starting+ " , " + n1.finishing+")");
							finish=n1.finishing;
						}
					
						
					
					
				}
				
			}
		}

	
	
	




public class Greedy {
	
	public static void main(String[] arr) {

		
		
		Activity activity = new Activity();
		activity.add(2,4);
		activity.add(3,5);
		activity.add(0,6);
		activity.add(5,7);
		activity.add(3,8);
		activity.add(5,9);
		activity.add(6,10);
		activity.add(8,11);
		activity.add(8,12);
		activity.add(2,13);
		activity.add(12,14);
	
		activity.selection( );
		
		
	     
		
	}
	

}
