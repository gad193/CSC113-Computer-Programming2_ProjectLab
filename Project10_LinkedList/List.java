// write your information
// Name :
// ID :
// Lab instructor :
//------------------ class ------- list -----------------------

class -------List {

	private node head;

	public -------List() {
		head = null;
	}

	public boolean isEmpty() {
		return head == null;
	}
	
// insert a ------- at the front of the list
	public void InsetAtfront (------- data){
		node n = new node(data);
		if(isEmpty())
			head=n;
		else
		{
			n.setNext(head);
			head=n;
		}	
	}


// print 
	public void print() {
		node current = head;
		while (current != null) {
			System.out.println("-------" + current.getData().-------);
			current = current.getNext();
		}
	}
}  // end of class -------List
