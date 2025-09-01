public class benguin extends bird {

public benguin (String name , double weight){
super(name , weight);
}

public void eat(){
System.out.println("I LIKE TO EAT FISH");
}

public String toString(){

return "benguin: "+ "name :"+ " "+getname() + " "+"weight : " + getweight() ;
}
}
