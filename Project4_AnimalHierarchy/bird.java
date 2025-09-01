public abstract class bird extends animal 
{

public bird(String name , double weight){
super(name , weight);
}

public String toString(){

return "bird "+"name : "+ getname() +" "+ "weight : " + getweight() ;
}
}

