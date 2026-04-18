package package_DSA;

class Queue1{
	int arr[]=new int[5];
	int front=0;
	int rear=-1;
	
	public boolean isEmpty() {
		if(rear==-1) {
			System.out.println("Queue is empty");
			return true;
		}
		return false;
	}
	
	public boolean isFull() {
		if(rear==arr.length-1) {
			System.out.println("Queue is overflow");
			return true;
		}
		return false;
	}
	
	public void enqueue(int data){
		if(isFull()) {
			return;
		}
		rear++;
		arr[rear]=data;	
		System.out.println("Data inserted "+data);
		
	}
	
	public int peek(){
		int peek=arr[front];
		return peek;
	}
	
	
	public int dequeue(){
		if(isEmpty()) {
			return -1;
		}
		int delete_data=arr[front];
		front++;
		return delete_data;
		
	}
}
public class Queue {

	public static void main(String[] args) {
		Queue1 queque = new Queue1();
		queque.enqueue(1);
		queque.enqueue(2);
		queque.enqueue(3);
		queque.enqueue(4);
		queque.enqueue(5);
		queque.enqueue(6);
		System.out.println("data deleted "+queque.dequeue());
		queque.enqueue(7);
		System.out.println("data deleted "+queque.peek());
	}

}
