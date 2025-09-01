public class shape {
protected String color;
protected double area;

public shape (String color){
this.color=color;
}

public void setcolor (String color){
this.color=color;
}

public String getcolor(){
return color ;
}

public void setarea (double area){
this.area=area;
}

public double getarea(){
return area ;
}

public String toString() {
return "color : "+color+" "+ "area : " +area ;
}
}
