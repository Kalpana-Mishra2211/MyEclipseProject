package package_DSA;


	class Node{
		int data;
		Node next;
		
		public Node(int data){
			this.data=data;
			this.next=null;			
		}
		Node head;
	}
	

 class linked_list{
	class Node{
		int data;
		Node next;
		
		public Node(int data){
			this.data=data;
			this.next=null;			
		}
		Node head;
	}
}
	
	    public static Node reverseKGroup(Node head, int k) {
	        // Step 1: Check if there are at least k nodes to reverse
	        Node current = head;
	        int count = 0;

	        while (current != null && count < k) {
	            current = current.next;
	            count++;
	        }

	        // If there are fewer than k nodes, return the head as is
	        if (count < k) return head;

	        // Step 2: Reverse the first k nodes
	       Node prev = null;
	        current = head;
	        for (int i = 0; i < k; i++) {
	            Node next = current.next;
	            current.next = prev;
	            prev = current;
	            current = next;
	        }

	        // Step 3: Connect the reversed part with the rest of the list
	        head.next = current; // Link the last node of the reversed part to the remaining nodes
	        if (current != null) {
	            head.next = reverseKGroup(current, k); // Recursively reverse remaining groups
	        }

	   

	public boolean search(Node head,int data){
		
		Node temp=head;
		while(temp.next!=null) {
			if(temp.data==data) {
				System.out.println(temp.data+" "+"Found the data");
				return true;
			}
			temp=temp.next;
		}
		System.out.println(data+" "+"Not Found the data");
		return false;
	}
	
	public void addlast(Node head,int data){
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
	
	public void addFirst(Node head,int data) {
		Node newNode= new Node(data);
		if(head==null) {
			head=newNode;
			return;
		}
		newNode.next=head;
		head=newNode;
	}
	
	public void addMid(Node head,int data ,int index){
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
	
	
    public void removeAtFirst(Node head) {
    	if(head==null) {
			System.out.print("Head is empty");			
			return;
		}
    	Node temp=head;
        head=temp.next;
         
   }
    
    public void removeAtlast(Node head) {
    	if(head==null) {
			System.out.print("Head is empty");			
			return;
		}
    	if(head.next==null) {
		head=null;
		}
    	Node temp=head;
        while(temp.next.next!=null) {
        	temp=temp.next;
        }
        temp.next=null;
         
   }
    
    
    public void removeAtIndex(Node head,int index) {
    	if(head==null) {
			System.out.print("Head is empty");			
			return;
		}
    int count=1 ;
    Node temp=head;
        while(count!=index-1) {
        	temp=temp.next;
        	count++;
        }
        temp.next=temp.next.next;
         
   }
	
	public void display(Node head) {
		Node temp = head;
		while(temp!=null) {
			//System.out.println(temp+" ");
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
		
		System.out.println();
	}
}


public class LinkedList {

	public static void main(String[] args) {
		linked_list list = new linked_list();
	list.addlast(head,1);
	list.addlast(head,2);
	list.addlast(3);
	list.addlast(4);
	list.addlast(5);


	}

}
