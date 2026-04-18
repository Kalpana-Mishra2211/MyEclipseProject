package package_DSA;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.List;
import java.util.*;

 class Node implements Comparable<Node>{
    int dest;
    int weight;

    Node(int dest, int weight) {
      
        this.dest = dest;
        this.weight = weight;
    }

	@Override
	public int compareTo(Node cmp) {
	if(this.weight<cmp.weight) {
		return -1;
	}
	else if(this.weight>cmp.weight) {
		return 1;
	}
	return 0;
	
	}
 }
class Graph1{
	
	
public void addEdges(List <List<Integer>> graph,int src,int dest ) {
	graph.get(src).add(dest);
	graph.get(dest).add(src);
}

public void addEdges_node(List <List<Node>> graph_node,int src,int dest,int weight ) {
	graph_node.get(src).add(new Node(dest,weight));
	graph_node.get(dest).add(new Node(src,weight));
	
}

public void print_node(List <List<Node>> graph_node,int vertices ) {
	for(int i=0;i<vertices;i++) {
		System.out.print(i+" -> ");
		for(Node node:graph_node.get(i)) {
			System.out.print("("+i +" to "+ node.dest +")" +" Weight is : "+ node.weight+" ");
		}
		System.out.println();
	}
}

public boolean cyclic(	List <List<Integer>> graph,boolean track[],int parent,int start) {
	
	track[start]=true;
	
	for(int dest:graph.get(start)) {
		if(track[dest]&&dest!=parent){
			return true;
		}
		else if(!track[dest]) {
			return cyclic(graph,track,start,dest);
		}
	}	
	return false;
}

public void dijkastra(List<List<Node>> graph_node,int str,int vertices) {
	int newDest[]=new int [vertices];
	for(int i=0;i<vertices;i++) {
		newDest[i]=Integer.MAX_VALUE;
	}
	
	Queue<Node> pq=new PriorityQueue<>();
	boolean track[]= new boolean[vertices];
	dijkastraUtil(graph_node,str,track,newDest,pq);
	for(int i=0;i<newDest.length;i++) {
		System.out.print(newDest[i]+" ");
	}
}

public void dijkastraUtil(List<List<Node>> graph_node, int str, boolean[] track, int[] newDest, Queue<Node> pq) {
	pq.add(new Node(str,0));
	 newDest[str]=0;
	while(!pq.isEmpty()) {
		Node u=pq.poll();
		track[u.dest]=true;
		for(Node v:graph_node.get(u.dest)) {
			if(newDest[u.dest]+v.weight<newDest[v.dest]) {
				newDest[v.dest]=newDest[u.dest] + v.weight;
				if(!track[v.dest]) {
					pq.add(v);
				}
			}
		}
		
	}
	
}

public void print(List <List<Integer>> graph,int vertices ) {
	for(int i=0;i<vertices;i++) {
		System.out.print(i+" -> ");
		for(int data:graph.get(i)) {
			System.out.print(data+" ");
		}
		System.out.println();
	}
}

public void bfs(List<List<Integer>> graph,int str,int vertices){
	Queue<Integer> queue=new LinkedList<>();
	boolean visited[]=new boolean[vertices];
	queue.add(str);
	//visited[str];
	
	while(!queue.isEmpty()){
		int str1=queue.remove();
	if(visited[str1]==false) {
			System.out.print(str1+" ");
			visited[str1]=true;
		
	for(int i:graph.get(str1)) {
		  queue.add(i);}}}
	
}

public void dfs(List<List<Integer>> graph,int str,boolean visited[]){
	Queue<Integer> queue=new LinkedList<>();
	//boolean visited[]=new boolean[vertices];
	queue.add(str);
	System.out.print(str+" ");
	visited[str]=true;
	
	for(int i:graph.get(str)) {
		if(!visited[i]) {
			dfs(graph,i,visited);
		}
	}
 }	
}


public class Graph_using_List {

	public static void main(String[] args) {
		Graph1 g=new Graph1();
		
		int vertices=6;
		boolean visited[]=new boolean[vertices];
		List <List<Node>> graph_node= new ArrayList<>();
		for(int i=0;i<vertices;i++) {
			graph_node.add(new LinkedList<Node>());
		}
		List <List<Integer>> graph= new ArrayList<>();
		for(int i=0;i<vertices;i++) {
			graph.add(new LinkedList<Integer>());
		}
		
//    	g.addEdges(graph,0,1);
//		g.addEdges(graph,0,2);
//		g.addEdges(graph,1,2);
//		g.addEdges(graph,1,4);
//    	g.addEdges(graph,2,3);
//		g.addEdges(graph,2,4);
//    	g.addEdges(graph,3,4);
//    	g.addEdges(graph,5,6);
//    	
//    	boolean r=g.cyclic(graph, visited, -1, 0);
//    	if(r) {
//    		System.out.println("Cyclic exist");
//    	}
//    	else {
//    		System.out.println("Cyclic dosen't exist");
//     	}
//    	
    	
//    	g.addEdges(graph,0,1);
//		g.addEdges(graph,1,2);
//		g.addEdges(graph,1,4);
//		g.addEdges(graph,3,4);
//    	g.addEdges(graph,4,5);
//
//    	
//    	g.findpath(graph, visited, 0, 5);
//    	
	
	//g.print(graph, vertices);
//		g.bfs(graph,2,5);
//		System.out.println();
//		g.dfs(graph, 4, visited);
		
	g.addEdges_node(graph_node,0,1,4);
   	g.addEdges_node(graph_node,0,5,2);
   	g.addEdges_node(graph_node,1,2,3);
	g.addEdges_node(graph_node,1,4,3);
   	g.addEdges_node(graph_node,2,3,2);
   	g.addEdges_node(graph_node,3,4,1);
   	g.addEdges_node(graph_node,4,5,3);
  	
    


	g.print_node(graph_node,vertices);
	g.dijkastra(graph_node,0,vertices);
	}
}
