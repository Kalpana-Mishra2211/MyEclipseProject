package package_DSA;

import java.util.Scanner;

import package_DSA.TreeNode.Node;

class TreeNode{
	Scanner sc = new Scanner(System.in);
	
	static Node root;
	class Node{
		Node left;
		int data;
		Node right;
		Node(int data){
			this.data=data;
		}
		
	}
	
	public Node tree_add_data(Node root){
		System.out.println("enter data:");
		int data=sc.nextInt();
		if(data==-1) {
			return null;
		}
		Node newNode = new Node(data);
	
		System.out.println("Enter Data in the Left Node "+data);
		newNode.left=tree_add_data(newNode.left);
		
		System.out.println("Enter Data in the Right Node "+data);
		newNode.right=tree_add_data(newNode.right);
		
		root=newNode;		
		return root;
		
	}
	
	public Node binary_serarch_tree(Node root,int data){
	    if(root==null) {
		return new Node(data);
	    }
	      if(root.data>data) {
	    	root.left=binary_serarch_tree(root.left,data);
	    }
	    else if(root.data<data) {
	    	root.right=binary_serarch_tree(root.right,data);
	    }		
		return root;
	}
	
	public void inorder(Node root) {
		 if (root == null) {
		        return; 
		    }
		inorder(root.left);
		System.out.print(root.data+" ");
		inorder(root.right);
	}
	
	public void search(Node root,int key) {
		 if (root == null) {
			 System.out.println("Key not found " + key);
		        return; 
		    }
		 
		 if(root.data==key) {
			 System.out.println("key found "+key);
			 return ;
		 }
		 else if(root.data>key){
			 search(root.left,key);
			}
			 
			 else if(root.data<key){
				 search(root.right,key);
			}
	}
	public int nodeCount(Node root){
		if(root==null) {
			return 0;
		}
		
		int a=nodeCount(root.left);
		int b=nodeCount(root.right);
		return a+b+1;
		}
	
	public int levelCount(Node root){
		if(root==null) {
			return 0;
		}
		
		int a=nodeCount(root.left);
		int b=nodeCount(root.right);
		if(a>b) {
			return a;
		}
		else {
			return b;
		}
		}
	
	public boolean sameOrNot(Node root,Node root2){
		
		if(root==null&&root2==null) {
			System.out.println("true");
			return true;
		}
		
		if(root==null||root2==null) {
			return false;
		}
		System.out.println("root Data "+root.data);
		System.out.println("root2 Data "+root2.data);
		
	return (root.data==root2.data&&
			sameOrNot(root.left,root2.left)&&sameOrNot(root.right,root2.right));	

}
	}

public class Tree {

	public static void main(String[] args) {
		Node root=null;
		TreeNode tree = new TreeNode();
		int arr[]= {6,3,7,5,8,9,1,2,44};
//		root=tree.tree_add_data(root);
//		System.out.println("Number of Node"+tree.nodeCount(root));
//		System.out.println("Level of Node"+tree.levelCount(root));
//
//		TreeNode tree2 = new TreeNode();
//		Node root2=null;
//		root2=tree2.tree_add_data(root2);
//		System.out.println("SameOrNot "+tree.sameOrNot(root,root2));
		
		for(int i=0;i<arr.length;i++) {
			root=tree.binary_serarch_tree(root,arr[i]);
		}
		//System.out.print(root);
		tree.inorder(root);
		System.out.println();
		tree.search(root, 44);
		
	}

}
