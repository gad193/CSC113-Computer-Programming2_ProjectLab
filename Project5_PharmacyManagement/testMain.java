public class testMain {

    public static void main(String args[]) {
       painKill list[] = new painKill[3];
       
    list[0] = new panadol(40 , 3 , 9);
    list[1] = new panadol(60 , 1 , 22);
    list[2] = new panadol(20 , 4 , 10);
    
    for(int i = 0 ; i<3 ; i++){
     if(((panadol)list[i]).isExpired(27))
   ((panadol)list[i]).display();
  System.out.println("patient No "+ i+ "\n he needed dose = "+list[i].calDose(64 , 7));
 }
}}
