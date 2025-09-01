public class square extends shape{
private double side ;

public square(String color , double side) {
super(color);
this.side=side;
setarea(side*side);
}


public double calculateArea() {
area = side * side ;

return area;
}

public String toString() {
return "square : " + super.toString() +" " +"side : "+ side ;
}
}