package package_DSA;

 class TriesDt
{
	 
	 class Node{
		Node children[];
		boolean eow;
	
  public Node(){
		Node children[]=new Node[26];
		for(int i=0;i<26;i++) {
			children[i]=null;
		}
		eow=false;} }
	 
	 
	 Node root = new Node();
	 public void insert(String word) {
		 Node temp=root;
		 
		 for(char ch:word.toCharArray()) {
			 int index=ch-'a';
			 if(temp.children[index]==null) {
				 temp.children[index]=new Node();
			 }
			 temp=temp.children[index];
			 if(index==word.length()-1) {
				 root.children[index].eow=true;
			 }
			
		 System.out.print("Done");
		 }
	 }
}

public class Tries {
	public static void main(String[] arr) {
String words[]= {"kalpana","Shubhi","Shub","kal"};
TriesDt t = new TriesDt();
for(String word:words) {
	t.insert(word);
}
}
}
