import java.util.*;
public class Report
{
public static void main(String[] args){
Scanner input = new Scanner(System.in);
//1
Contact c1=new Contact("nora@hotmail.com" , "0551234567");
Student s1 = new Student("455","Nora",c1, 15 , 15 , 30 , 4.0);
Contact c2=new Contact("sara@gmail.com" , "0501234567");
Student s2 = new Student("3A#","Sara",c2, 22 , 18 , 33 , 4.5);
Contact c3=new Contact("amal@outlook.com" , "0541234567");
Student s3 = new Student("49933","Amal",c3,16 , 22 , 40 , 3.8);
Contact c4=new Contact("lama@yahoo.com", "0531234567 ");
Student s4 = new Student("6?B44","Lama",c4, 25 , 25 , 38, 4.9);
//2
System.out.println("\nAll students data after they are created successfully: \n");
s1.printStudent();
s2.printStudent();
s3.printStudent();
s4.printStudent();
//3
System.out.print("Enter a new value for Mid1 exam for s1: ");
double newvalue = input.nextDouble();
s1.updateMark(newvalue,0);
//4
System.out.print("Enter a new value for Mid2 exam for s2: ");
newvalue = input.nextDouble();
s2.updateMark(newvalue,1);
//5
System.out.print("Enter a new value for Final exam for s3: ");
newvalue = input.nextDouble();
s3.updateMark(newvalue,2);
//6
System.out.println("The Final Exam average = "+calcuAvg(s1,s2,s3,s4));
//7
System.out.println("All students data after updating some marks: \n ");
s1.printStudent();
s2.printStudent();
s3.printStudent();
s4.printStudent();
}// end main 
public static double calcuAvg(Student s1, Student s2, Student s3, Student s4)
{
double avg =(s1.getFinal() + s2.getFinal() + s3.getFinal() + s4.getFinal() ) 
/ 4.0;
return avg;
}
}
