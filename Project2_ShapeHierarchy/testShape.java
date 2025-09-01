public class testShape {
public static void main(String[]args ){
shape o1 = new shape("green");
circle o2 = new circle("blue" , 2.0);
square o3 = new square("red" , 3.0);

System.out.println(o1.toString());
System.out.println(o2.toString() + "area : "+ o2.calculateArea());
System.out.println(o3.toString() + "area : "+ o3.calculateArea());
}
}