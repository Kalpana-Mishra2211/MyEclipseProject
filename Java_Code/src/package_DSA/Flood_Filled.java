package package_DSA;
import java.util.LinkedList;
import java.util.Queue;

class flood{
	
	int vertices;
	int graph[][];
	char label[]= {'A','B','C','D'};
	char label2[]= {'A','B','C','D','E','F'};
	
	
	flood(int vertices){
		this.vertices=vertices;
		this.graph=new int[vertices][vertices];
	}
	
public	void addEdges(int src ,int dest) {
		graph[src][dest]=1;
		graph[dest][src]=1;
	}
	
	public void floodfill(int src,int sc,int oldcolor,int newColor) {

		int row=graph.length;
		int col = graph[0].length;
		 DFS(src,sc,oldcolor,newColor,row,col);
		
	}
	
	public void floodfillBFS(int sr,int sc,int oldcolor,int newcolor) {

		int row=graph.length;
		int col = graph[0].length;
		 BFS(sr,sc,oldcolor,newcolor,row,col);
		
	}
	


	 void DFS(int sr,int sc,int oldcolor,int newColor,int row,int col) { 
		if(sr<0||sc<0||sr>row||sc>col) {
			return;
		}
		if(graph[sr][sc]!=oldcolor) {
			return;
		}
		
		graph[sr][sc]=newColor;
		//top
         DFS(sr-1,sc,oldcolor,newColor,row,col);
         //right
         DFS(sr,sc+1,oldcolor,newColor,row,col);
         //left
         DFS(sr,sc-1,oldcolor,newColor,row,col);
         //bottom
         DFS(sr+1,sc,oldcolor,newColor,row,col);
	}
	
	void BFS(int sr ,int sc,int oldcolor ,int newcolor,int row,int col) {
		  Queue<int[]> queue = new LinkedList<>();
		  int direction[][]= {{-1,0},{0,1},{0,-1},{1,0}};	
		  queue.add(new int[]{sr, sc});
		  graph[sr][sc]=newcolor;
		  
		  while(!queue.isEmpty()){
			  int data[]=queue.remove();
			  int r=data[0];
			  int c=data[1];
			  
			  for(int dest[]:direction){
				  int newR = r + dest[0];
	              int newC =c + dest[1];
	              if (newR>= 0 && newR < row && newC >= 0 && newC < col && graph[newR][newC] == oldcolor) {
	                    graph[newR][newC] = newcolor; // Replace the color
	                    queue.add(new int[]{newR, newC});   // Add neighbor to queue
	                }
			  }
			  
		  }
		  
	}
	
	
	void printGraph() {
		System.out.print( "  ");
		for(int i=0;i<label.length;i++) {
			System.out.print(label[i]+ " ");
		}
		System.out.println();
		for(int i=0;i<vertices;i++) {
			for(int j=1;j<=1;j++) {
				System.out.print(label[i]+ " ");
			}
			
			for(int j=0;j<vertices;j++) {
				System.out.print(graph[i][j]+ " ");
			}
			System.out.println();
		}
	
	}
	

}


public class Flood_Filled {

	public static void main(String[] args) {
		
		flood g = new flood(4);
		   g.addEdges(0,0);
	      g.addEdges(0,1);
	      g.addEdges(1,2);
	      g.addEdges(2,3);
	  	g.floodfill(0,0,1,2);
	    g.printGraph();
	  	 System.out.println();
	    g.addEdges(0,0);
	      g.addEdges(0,1);
	      g.addEdges(1,1);
	      g.addEdges(1,2);
	      g.addEdges(2,3);
	g.floodfillBFS(0,0,1,2);

	      
	      g.printGraph();
		
	}
}
