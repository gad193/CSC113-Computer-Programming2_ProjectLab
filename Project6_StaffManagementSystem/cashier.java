import java.util.*;

class cashier extends staff{

private int overtime;

public cashier(String n, int id, double s, int h , int o) {
 super(n,id,s,h);
 overtime = o;
}
  
public int getallowance(){
 int allowance = 0;
 Scanner input = new Scanner(System.in) ;
     
 while(true){
 try{ allowance = getSalary() * overtime / (getHours() * 100);
 break;
} catch(ArithmeticException e) {
System.out.println("error :" + e);
 System.out.println("enter new overtime val");
overtime = input.nextInt();
}
} return allowance;
} 
public String toString() {
return super.toString() + "overtime= " + overtime + "allowance = "+ getallowance() ;
}

public int getOvertime() {
return overtime;
}

public void setOvertime(int o) {
overtime = o;
 }}