package Grooming;



public final class LinkListPractice {

	static Node head;
	static  class Node{
		int data;
		Node next;
		public 	Node(int data) {
			this.data = data;
			this.next = null;
		}
		
		
	} 
	public static void addLast() {
	    if(head == null) {
	        System.out.println("List is empty");
	        return;
	    }

	    Node curNode = head;

	    while(curNode != null) {
	        System.out.println(curNode.data);  // 👈 pehle print
	        curNode = curNode.next;           // 👈 fir move
	    }
	}
	public static void main(String[] args) {
	    LinkListPractice lo = new LinkListPractice();
	    lo.addLast();
	    lo.addLast();
	    lo.addLast();

	 
	}

}

