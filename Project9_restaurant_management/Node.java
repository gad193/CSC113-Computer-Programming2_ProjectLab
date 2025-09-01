public class Node {
 private Restaurant data;
   private Node next;
	
   public Node(Restaurant data) {
      this.data = data;
      this.next = null;
   }
   public void setData(Restaurant data) {
      this.data = data;
   }
   public Restaurant getData() {
      return data;
   }
   public void setNext(Node next) {
      this.next = next;
   }
   public Node getNext() {
      return next;
   }
}  // end class Node
