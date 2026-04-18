package package_DSA.Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Graph_List{
	public void addEdges(List<List<Integer>> graph, int src,int des,int vertex){
	graph.get(src).add(des);
	graph.get(des).add(src);
	}	
	
	void print(List<List<Integer>> graph,int vertex) {
		for(int i=0;i<vertex;i++) {
			System.out.print(i+"->");
			{
				for(int neighbor:graph.get(i)){
					System.out.print(neighbor+" ");
				}
				System.out.println();
			}
		}
	}
	
	
   boolean dfs(List<List<Integer>> graph, int current, int destination,boolean track[]) {
	 
	   Queue<Integer> queue=new LinkedList<>();
	   queue.add(current);
        track[current]=true;

        if (current == destination) {
            return true;
        }

        for (int neighbor : graph.get(current)) {
            if (!track[neighbor]) {
                if (dfs(graph, neighbor, destination, track)) {
                    return true;
                }
            }
        }

        queue.remove(queue.size() - 1); // Backtrack
        return false;
    }
	
	void DFS(List<List<Integer>> graph,boolean track[],int str){
		track[str]=true;
		System.out.print(str+" ");
		for(int neighbor:graph.get(str)) {
			if(!track[neighbor]) {
			DFS(graph ,track,neighbor);
			}
		}
	}
	
	void path(List<List<Integer>> graph,boolean track[],int curr,String path,int trg) {
		
	
		if(curr==trg) {
			System.out.println(path);
			return;
		}
		
		for(int i:graph.get(curr)) {
			if(!track[i]) {
				track[curr]=true;
				path(graph,track,i,path+i,trg);
				
			}
		}
	}
	
	void BFS(List<List<Integer>> graph,boolean track[],int str){
		Queue<Integer> queue=new LinkedList<>();
		queue.add(str);
		
		while(!queue.isEmpty()) {
			int data= queue.remove();
			if(!track[data]) {
				System.out.print(data+" ");
				track[data]=true;
			for(int neighbor:graph.get(data)) {	
					queue.add(neighbor);
			
			}
			}
		}
	}
	
}

public class Create_GraphUsing_List {

	public static void main(String arr[]) {
		int vertex=7;
		boolean track[]=new boolean[vertex];
		List<List<Integer>> graph =new ArrayList<>();
		for(int i=0;i<vertex;i++){
			graph.add(new LinkedList<Integer>());
			}
		
		Graph_List g=new Graph_List();
		g.addEdges(graph, 0, 1, vertex);
		g.addEdges(graph, 0, 2, vertex);
		g.addEdges(graph, 1, 3, vertex);
		g.addEdges(graph, 2, 4, vertex);
		g.addEdges(graph, 3, 4, vertex);
		g.addEdges(graph, 3, 5, vertex);
		g.addEdges(graph, 4, 5, vertex);
		g.addEdges(graph, 5, 6, vertex);
		
		g.print(graph, vertex);
		
		System.out.println();
		//g.path(graph, track, 0, "0", 5);

		g.BFS(graph, track, 0);

	
		
		System.out.println();

	
	   
		
	}
}
