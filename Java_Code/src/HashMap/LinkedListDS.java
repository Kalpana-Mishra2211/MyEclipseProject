package HashMap;

import package_DSA.linked_list.Node;

class LinkedList<Data> {
	Node head;
	 class Node{
		Data data;
		Node next;
	
	 Node(Data data){
		 this.data=data;
		 this.next=null;
		 }
	 }
	 
	 
		public void addDatafirst(Data data) {
			Node newNode= new Node(data);
			if(head==null) {
				head=newNode;
				return;
			}
			newNode.next=head;
			head=newNode;
		}
		
		
		public void addlast(Data data){
			Node newNode= new Node(data);
			if(head==null) {
				head=newNode;
				return;
			}
			
			Node temp = head;
			while(temp.next!=null) {
				temp=temp.next;
			}
			temp.next=newNode;
		}
		
		public void addMid(Data data ,int index){
			Node newNode= new Node(data);
			int count=1;
			if(head==null) {
				return;
			}
			
			Node temp = head;
			while(count!=index-1) {
				count++;
				temp=temp.next;
			}
			newNode.next=temp.next;
			temp.next=newNode;
			
		}
		public void display() {
			Node temp = head;
			while(temp!=null) {
				//System.out.println(temp+" ");
				System.out.print(temp.data+" ");
				temp=temp.next;
			}
			
			System.out.println();
		}
		
	 
}

public class LinkedListDS {

	public static void main(String arr[]) {
		LinkedList<Integer> list = new LinkedList<Integer>();
		list.addDatafirst(1);
		list.addDatafirst(2);
		list.addDatafirst(3);
		list.addDatafirst(4);
		list.display();
		
	}
}
