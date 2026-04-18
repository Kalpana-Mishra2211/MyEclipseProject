package package_DSA;



class doubly_linked_list{
	Node head;
//	Node previous;
	Node last = null;
	class Node {
		Node previous;
		int data;
		Node next;
		Node(int data){
			previous=null;
			this.data=data;
			next=null;
		}}
	
	public void addfirst(int data) {
		Node newNode=new Node(data);
		if(head==null) {
			head=newNode;
			return;
		}
		newNode.next=head;
		head.previous=newNode;
		head=newNode;
		
		}
	public String lastIndex() {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
		
	
		return "temp";
	}
	
	public void addTail(int data) {
		Node newNode = new Node(data);
		if(head==null) {
			head=newNode;
			return;
		}
		Node temp = head;
		while(temp.next!=null) {
			temp=temp.next;
		}
		newNode.previous=temp;
		temp.next=newNode;
		last=newNode;
		System.out.println(last);
	}
	
	public void addAtMid(int data,int index) {
		Node newNode =new Node(data);
		if(head==null) {
			return;
		}
		int count=1;
		Node temp = head;
		while(count!=index-1) {
			temp=temp.next;
			count++;
		}
		temp.next.previous=newNode;
		newNode.next=temp.next;
		newNode.previous=temp;
		temp.next=newNode;
	}
	
	
	public void removeAtFirst(){
		if(head==null) {
			return;
		}
		
		Node temp = head;
		head = temp.next;
		temp.previous=null;
		}
	
	public void removeAtTail(){
		Node temp=head;
		while(temp.next.next!=null) {
			temp=temp.next;
		}
		temp.next=null;
		
	}
	
public void removeAtIndex(int index) {
	Node temp=head;
	int count=1;
	while(count!=index-1) {
		temp=temp.next;
		count++;
	}
	temp.next.next.previous=temp;
	temp.next=temp.next.next;
}	
	
	public void forwardDisplay() {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
		System.out.println();
	}
	
	public void BackwardDisplay() {
		Node temp=head;
		while(temp.next!=null) {
			temp=temp.next;
		}
		last=temp;
		
		System.out.println(last);
		
//		System.out.println(temp2.data);
			while(last !=null) {
				System.out.print(last.data+" ");
			last=last.previous;
			
		}
	}
}

public class Doubly_LL {

	public static void main(String[] args) {
		doubly_linked_list list = new doubly_linked_list();
        list.addfirst(45);
        list.addfirst(44);
        list.addfirst(43);
        list.addfirst(42);
        list.addfirst(41);
   // list.addTail(46);
//        list.addAtMid(22, 4);
//        list.removeAtFirst();
//        list.removeAtTail();
//        list.removeAtIndex(4);
//        
     list.forwardDisplay();
        list.BackwardDisplay();
	}
}
