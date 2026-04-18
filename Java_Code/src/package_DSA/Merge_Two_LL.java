package package_DSA;

import package_DSA.linked_list.Node;

class linked_list2{
	Node head;
	class Node{
		int data;
		Node next;
		
		Node(int data){
			this.data=data;
			this.next=null;			
		}
	}
	
	public void addlast(int data){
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
	
	public void display() {
		Node temp = head;
		while(temp!=null) {
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
		
		System.out.println();
	}

public void merge_sort(linked_list2 list1,linked_list2 list2) {
	
}
}
public class Merge_Two_LL {

	public static void main(String[] args) {
		linked_list2 list1 = new linked_list2();
		list1.addlast(13);
		list1.addlast(11);
		list1.addlast(13);
		list1.addlast(14);
		
		linked_list2 list2 = new linked_list2();
		list2.addlast(1);
		list2.addlast(2);
		list2.addlast(3);
		list2.addlast(24);
		

		linked_list2 list3 = new linked_list2();
		list3.merge_sort(list1,list2);
		
		
		
		
		
		

	}

}
