// Ghadah Alhoshan 443200505 
//Reema al kharaan 443200466

public class StudentList {
    private Node head;

	public StudentList() {
		head = null;
	}

	public int Size() {
      if(isEmpty())
return 0 ;
		Node current = head;
		int c = 0;
		while (current != null) {
			c++;
			current = current.getNext();
		}
		return c;
	}

	public boolean isEmpty() {
		return head == null;
	}

	public void insertAtFront(Student s) {
   Node newNode = new Node(s);
 if(!isEmpty())
 newNode.setNext(head);
head =  newNode;
   
	}

	public void display() {
   if(isEmpty())
   System.out.println("list is Empty");
 Node current=head;
 while(current !=null){
 System.out.println(current.getData().toString());
 current = current.getNext();
}
}}

