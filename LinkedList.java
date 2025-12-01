class Node{
    int data;
    Node next;
    Node prev;
    
    Node(int new_data){
        this.data = new_data;
        this.next = null;
        this.prev = null;
    }
}

public class LinkedList{
    public static void main(String[] args){
        Node head = new Node(10);
        
        head.next = new Node(20);
        head.next.prev = head;
        
        head.next.next = new Node(30);
        head.next.next.prev = head.next;
        
		System.out.println("Forward Traversal");
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data);
            if(temp.next != null){
                System.out.print(" <-> ");
            }
            temp = temp.next;
        }
		
		System.out.println();
		System.out.println("Backward Traversal");
		
		temp = head;
		while(temp.next != null){
			temp = temp.next;
		}
		while(temp != null){
            System.out.print(temp.data);
            if(temp.prev != null){
                System.out.print(" <-> ");
            }
            temp = temp.prev;
        }
	}
}