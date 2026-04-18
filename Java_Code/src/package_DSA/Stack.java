package package_DSA;

class Stack1{
	int arr[]= new int[5];
	int top=-1;
	
	boolean isEmpty() {
		if(top==-1) {
			return true;
		}
		return false;
	}
	
	boolean isFull() {
		if(top==arr.length-1) {
			return true;
		}
		return false;
	}
	
	public void push(int data){
		if(isFull()){
			System.out.println("Stack is Full");
			return;
		}
			top++;
			arr[top]=data;
			System.out.println("data is push "+arr[top]);
		}
	
	public int pop() {
		if(isEmpty()) {
			System.out.println("Stack is Empty");
		}
		int res=arr[top];
		top--;
		return res;
	}
	
	public int peek() {
		int peek=arr[top];
		return peek;
	}
}

public class Stack {

	public static void main(String[] args) {
	Stack1 stack = new Stack1();
	stack.push(1);
	stack.push(2);
	stack.push(3);
	stack.push(4);
	stack.push(5);
	
	System.out.println("data is poped "+stack.pop());
	stack.push(6);
	System.out.println("data is peeked "+stack.peek());

	}

}
