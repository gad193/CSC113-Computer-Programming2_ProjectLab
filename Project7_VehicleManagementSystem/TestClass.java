 import java.util.*;

public class TestClass {
    public static void main(String[] args) {
 Vehicle[] vList = new Vehicle[3];
 Scanner in = new Scanner(System.in);
for(int i = 0; i < 2; i++)
{
System.out.println("Enter ModelNo : ");
int m = in.nextInt();
System.out.println("Enter manufacturer");
String manuf = in.next();
System.out.println("EnterplateNo: ");
String plate = in.next();
int speed=0;
boolean sp = true;
while (sp)
{
try{
System.out.println("Enter speed: ");
speed= in.nextInt();
vList [i]= new Car( m, manuf, speed, plate );
sp = false;
}
catch (NegativeNumberException ex){
System.out.println(ex);
}}}
for (int i = 0; i < 2; i++) {
 System.out.println(vList[i].toString());
}
}}