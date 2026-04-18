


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
				System.out.print(temp.data+" ");
				temp=temp.next;
			}
			
			System.out.println();
		}
		
	
		public void clone1(Node head) {
			Node d = head;
		
		
			
			
			}
		
		
	 


public class LinkedListDS {

	public static void main(String arr[]) {
		LinkedList<Object> list = new LinkedList<>();
		list.addlast(2);
		list.addlast(2);
		list.addlast(3);
		list.addlast(4);
		list.addlast(5);
		list.addlast(6);
		list.addlast(7);
		list.addlast(8);
		
		
		//list.display();
		System.out.println();
		LinkedList<Object> list2 = new LinkedList<>();
		list2.clone1(list.head);
		//list2.display();
		
		
	}
}
