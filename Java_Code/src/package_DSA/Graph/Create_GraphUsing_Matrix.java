package package_DSA.Graph;
import java.util.LinkedList;
import java.util.Queue;

class Graphh{
	int graph[][];
	int vertex;
	Graphh(int vertex){
		this.vertex=vertex;
		this.graph=new int[vertex][vertex];
	}
	
	public void addEdges(int src,int des){
		graph[src][des]=1;
		graph[des][src]=1;
	}
	public void addEdges(int src,int des,int weight){
		graph[src][des]=weight;
		graph[des][src]=weight;
	}
	
	
	public void addEdges_directed(int src,int des){
		graph[src][des]=1;
	}
	public void addEdges_directed(int src,int des,int weight){
		graph[src][des]=weight;
	}
	
	public void DFS(boolean track[],int str){
	    System.out.print(str + " ");
		track[str]=true;
		for(int neighbor=0;neighbor< graph[str].length;neighbor++){
			if( graph[str][neighbor]==1&& !track[neighbor]) {
				DFS(track,neighbor);}
				}
		}
	
	
	public void BFS(boolean track[],int str){
	   Queue<Integer> queue = new LinkedList<>();
	   queue.add(str);
	
		
		while(!queue.isEmpty()){
			int data=queue.remove(); 
			if(!track[data]) {
			System.out.print(data+" ");
			for(int neighbor=0;neighbor< graph[str].length;neighbor++){
				if( graph[str][neighbor]==1&& !track[neighbor]) {
					DFS(track,neighbor);}
					}
			}
			}
	
		}
			
			
					
		
		
	public void print(){
		System.out.print( "    ");
		for(int i=0;i<vertex;i++) {
			System.out.print(i+ " ");
		}
		System.out.println();
		
		for(int i=0;i<vertex;i++) {
			System.out.print(i +" ");
			System.out.print("| ");
			
			for(int j=0;j<vertex;j++) {
				System.out.print(graph[i][j]+" ");
			}
			System.out.println();
		}
	}
}



public class Create_GraphUsing_Matrix {

	public static void main(String arr[]) {
	int vertex=4;
    boolean track[]=new boolean[vertex];	   
 
	Graphh g =new Graphh(4);

	g.addEdges(0, 1);
	g.addEdges(2, 1);
	g.addEdges(2, 3);
	g.addEdges(3, 0);
	g.print();
//	g.DFS(track, 0);
	 System.out.println();
	g.BFS(track, 0);
	 System.out.println();
//	g.addEdges(0, 1,4);
//	g.addEdges(2, 1,5);
//	g.addEdges(2, 3,6);
//	g.addEdges(3, 0,7);
//	g.print();
//	 System.out.println();
//	 Graphh g1 =new Graphh(4);
//	g1.addEdges_directed(0, 1);
//	g1.addEdges_directed(2, 1);
//	g1.addEdges_directed(2, 3);
//	g1.addEdges_directed(3, 0);
//	g1.print();
//	 System.out.println();
//	g1.addEdges_directed(0, 1,4);
//	g1.addEdges_directed(2, 1,5);
//	g1.addEdges_directed(2, 3,6);
//	g1.addEdges_directed(3, 0,7);
//	g1.print();
//	
//	
	}
}
