public class hawk extends bird 
{
private int maxFlightHeight;
private animal favPrey;

public hawk(String name , double weight , int maxFlightHeight , animal favPrey ){
super(name , weight);
this.maxFlightHeight=maxFlightHeight;
this.favPrey=favPrey;
}

public void eat(){
System.out.println("I LIKE TO EAT PIRDS");
}

public boolean fliesHigh(){

return maxFlightHeight>40 ;
}

public String toString(){

return "hawk : "+"name : "+ getname() +" "+  "weight : " + getweight()+" "+ "maxFlightHeight : "+ maxFlightHeight +" "+ "favPrey " + favPrey ;
}
}