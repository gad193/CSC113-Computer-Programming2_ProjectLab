// Ghadah Alhoshan 443200505 
//Reema al kharaan 443200466
class Node {
	private Student data;
	private Node next;

	public Node(Student s) {    
		data = s;
		next = null;
	}

	public void setNext(Node nextS) {
		next = nextS;
	}

	public Node getNext() {
		return next;
	}

	public void setData(Student s) {
		data = s;
	}

	public Student getData() {
		return data;
	}
}
