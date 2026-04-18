package package_DSA;



class Circulary_LL{
	Node head;

	class Node{
		int data;
		Node next;
		Node(int data){
			this.data=data;
		    next=null;
		}
	}
	
	public void addatlast(int data){
		Node newNode = new Node(data);
		if(head==null) {
			head=newNode;
			newNode.next=head;
			return;
		}
		Node temp=head;
		while(temp.next!=head) {
			temp=temp.next;
			}
		temp.next=newNode;
		newNode.next=head;         
		}

	
	public void addAtFirst(int data){
		Node newNode = new Node(data);
		if(head==null) {
			head=newNode;
			newNode.next=head;
			return;
		}
	     newNode.next=head;
	     head=newNode;
	        
		}
	
	public void display() {
		Node temp = head;
	System.out.println(temp.next);
	System.out.println(head.next);
        do{ 
            System.out.print(" "+ temp.data);  
            temp = temp.next;  
        }while(temp.next != head.next);	
       
		
	}
}



public class Circularly_Linked_List {

	public static void main(String[] args) {
		Circulary_LL list=new Circulary_LL();
		list.addatlast(33);
		list.addatlast(24);
		list.addatlast(21);
		list.addatlast(22);
		list.addAtFirst(1);
		list.display();


	}

}
