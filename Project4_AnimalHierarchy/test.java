public class test {

public static void main (String[]args){

benguin b1 = new benguin ("prey1" , 20);
benguin b2 = new benguin ("prey2" , 30);

animal n[] = new animal[3];
 n[0] = new benguin("benguin1" , 0.5 );
 n[1] = new hawk("hawk_1" , 1 , 60 , b1);
 n[2] = new hawk("hawk_2" , 0.80 , 50 ,b2);
 
 for(int i = 0 ; i < n.length ; i++ ) {
 if(n[i] instanceof hawk)
 if(((hawk)n[i]).fliesHigh() == true)
   System.out.println("hawk" + i + "can fly" );
   else 
   System.out.println("hawk" + i + "cannot fly" );
 }
 
 for(int i = 0 ; i<n.length ; i++ ) {
    System.out.println(n[i].toString() );

 }
  
 }
 }


