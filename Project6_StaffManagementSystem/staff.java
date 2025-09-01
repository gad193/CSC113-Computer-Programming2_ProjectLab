import java.util.*;

public class staff {

private String name;
private  int id;
private double salary;
private  int hours;

    public staff(String n, int id, double s, int h) {
 name = n;
this.id = id;
salary = s;
hours = h;
 }

public String toString() {
 return "staff{" + "name=" + name + ", id=" + id + ", salary=" + salary + ", hours=" + hours + '}';
}

 public String getName() {
return name;
 }

 public void setName(String n) {
name = n;
}

public int getId() {
 return id;
 }

 public void setId(int id) {
 this.id = id;
 }

 public double getSalary() {
return salary;
}

 public void setSalary(double s) {
 salary = s;
 }

 public int getHours() {
 return hours;
}

 public void setHours(int h) {
 hours = h;
 }}