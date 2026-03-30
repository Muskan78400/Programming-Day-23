package Grooming;



public final class LL {

	static Node head;
	static  class Node{
		int data;
		Node next;
		public 	Node(int data) {
			this.data = data;
			this.next = null;
		}
		
		
	} 
	public static void addLast(int data ) {
		Node newNode = new Node(data);
		if(head == null) {
			head = newNode;
			return;
		}
		Node curNode = head;
		
		while(curNode.next != null) {
			curNode = curNode.next;
		}
		curNode.next = newNode;
	}
	public static void main(String[] args) {
	    LL lo = new LL();
	    lo.addLast(7);
	    lo.addLast(9);
	    lo.addLast(109);
	    lo.addLast(109);
	    lo.addLast(109);
	    Node curNode = head;   

	    while(curNode != null) {
	        System.out.print(curNode.data + " -> ");
	        curNode = curNode.next;
	    }
	    System.out.println("null");
	}

}
