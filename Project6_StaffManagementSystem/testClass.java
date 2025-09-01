import java.util.*;

public class testClass {

public static void main(String args[]) {
Scanner input = new Scanner(System.in) ;
 cashier[] slist = new cashier[3];
            
 for(int i = 0 ; i<2 ; i++){
 System.out.println("enter name : ");
 String name = input.next();
                
 System.out.println("enter id : ");
 int id = input.nextInt();
                
 double salary =0;
 while(true){
 try{
System.out.println("enter salary : ");
 salary = input.nextDouble();
 break;
}catch(InputMismatchException e){
 System.out.println("error :"+ e + "enter numper");
input.next();
 
 }}
 int hours = 0;
while(true){
 try{
System.out.println("enter hours : ");
hours = input.nextInt();
 break;
 }catch(InputMismatchException e){
 System.out.println("error :"+ e + "enter numper");
 input.next();
}}
                      
 System.out.println("enter overtime");
int overtime = input.nextInt();
                
slist[i]= new cashier ( name , id , salary , hours , overtime );
                
 }
for(cashier s : slist){
 if(s!= null){
 System.out.println(s.toString());
 }}}}
