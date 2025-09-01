public abstract class animal
{
private String name;
protected double weight;

public animal(String name , double weight){
this.name=name;
this.weight=weight;
}

public abstract void eat();

public void setname(String name){
this.name=name;
}
public String getname(){
return name;
}

public void setweight (double weight){
this.weight=weight;
}
public double getweight(){
return weight;
}

public String toString(){

return "name :"+" "+ name + " "+"weight : " +" "+ weight ;
}
}

