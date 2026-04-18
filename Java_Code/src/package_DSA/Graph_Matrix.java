package package_DSA;

class Graph3{
	int vertices;
	int graph[][];
	char label[]= {'A','B','C','D'};
	char label2[]= {'A','B','C','D','E','F'};
	
	Graph3(int vertices){
		this.vertices=vertices;
		this.graph=new int[vertices][vertices];
	}
	
	void addEdges(int src ,int dest) {
		graph[src][dest]=1;
		graph[dest][src]=1;
	}
	
	void addEdges( int src ,int dest,int weight) {
		graph[src][dest]=weight;
		graph[dest][src]=weight;
	}
	
	void addEdges_directed(int src ,int dest,int weight) {
		graph[src][dest]=weight;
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
	
	void printGraph2() {
		System.out.print( "  ");
		for(int i=0;i<label2.length;i++) {
			System.out.print(label2[i]+ " ");
		}
		System.out.println();
		for(int i=0;i<vertices;i++) {
			for(int j=1;j<=1;j++) {
				System.out.print(label2[i]+ " ");
			}
			
			for(int j=0;j<vertices;j++) {
				System.out.print(graph[i][j]+ " ");
			}
			System.out.println();
		}
	}
}

public class Graph_Matrix {
	public static void main(String[] args) {
Graph3 g = new Graph3(4);
      g.addEdges(0,0);
      g.addEdges(0,1);
      g.addEdges(0,3);
      g.addEdges(1,2);
      g.addEdges(2,3);
      
      g.printGraph();
      
      Graph3 g2 = new Graph3(6);
      g2.addEdges_directed( 0, 1, 2);
      g2.addEdges_directed( 0, 2, 3);
      g2.addEdges_directed( 0, 3, 1);
      g2.addEdges_directed( 2, 3, 7);
      g2.addEdges_directed( 2, 1, 4);
      g2.addEdges_directed( 2, 4, 5);
      g2.addEdges_directed( 3, 1, 8);
      g2.addEdges_directed( 3, 4, 6);
      g2.addEdges_directed( 4, 5, 9);
      
      g2.printGraph2();
   
      
      
	}


}
