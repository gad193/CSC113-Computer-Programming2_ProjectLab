public class circle extends shape{
private double radius ;

public circle(String color , double radius ) {
super(color);
this.radius=radius;
}

public double calculateArea() {
area = 3.14 * radius * radius ;
return area ;
}

public String toString() {
return "circle : " + super.toString() + " " +"radius : " + radius ;
}
}
