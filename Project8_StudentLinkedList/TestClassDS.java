// Ghadah Alhoshan 443200505 
//Reema al kharaan 443200466

public class TestClassDS {
public static void main(String[] args) {
      
StudentList obj = new StudentList();

Student s1 = new Student(11, "Sara", 4.65);
Student s2 = new Student(23, "Hind", 4.2);

obj.insertAtFront(s1);
obj.insertAtFront(s2);

System.out.println("numper of Student " + obj.Size());

System.out.println("all Student :" );
obj.display();
}
}