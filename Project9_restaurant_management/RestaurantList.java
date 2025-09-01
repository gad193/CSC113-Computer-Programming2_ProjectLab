public class RestaurantList {
private Node head;

   public RestaurantList() {
      head = null;
   }

   public boolean isEmpty() {
      return head == null;
   }
   public void insetAtBack(Restaurant data)
   {
      Node newNode = new Node(data);
   
      if (isEmpty()) {
         head = newNode;
      }
      
      else
      {
         Node current = head;
         while (current.getNext() != null)
            current=current.getNext();
         current.setNext(newNode); 
      }
   }  
   public void print() {
      Node current = head;
      while (current != null) {
         System.out.println("Restaurant name =" + current.getData().getName()+", Restaurant ID ="+current.getData().getID());
         current = current.getNext();
      }
   }


//this method divides the current restaurant list into two lists 
// la is a list with restaurant type 'A' , lk is a list with restaurant type 'K'.

   public void divideResturan(RestaurantList la , RestaurantList lk)
   {  
    Node current = head;
   Node pre = null;
   while(current != null){
    pre = current;
    current = current.getNext();
    if(current.getData().Type=='A')
    la.insetAtBack(pre.getData());
    else
    lk.insetAtBack(pre.getData());
   
     
   }
} } // end of class RestaurantList   

