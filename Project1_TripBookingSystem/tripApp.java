import java.util.Scanner;
public class tripApp {

 public static void main(String[] args) {
        
 Scanner input = new Scanner(System.in);
        
 trip t1 = new trip(11 , "redSeaCruise " ,300);
 
System.out.println("edd 2 passengers info ");
      
for(int i =0 ; i<2 ; i++) {
String name = input.next();
String mobileNo = input.next();
String email = input.next();

passenger p1 = new passenger (name ,mobileNo ,email  );
if(t1.addPassenger(p1))
 System.out.println("add passengers ");
 else
 System.out.println("cannot add passenger "); }
        
System.out.println(t1.toString());
  }}