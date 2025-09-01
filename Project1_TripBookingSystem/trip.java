public class trip {
 private String name ;
 private int numOfpass ;
 private int id ;
  passenger passengers[] ;
    
 public trip(trip t) {
 name=t.name;
 id=t.id ;
 numOfpass=0 ;
 passengers= new passenger [t.passengers.length];
 for(int i =0 ; i<numOfpass ; i++)
 passengers[numOfpass++]= t.passengers[i];
 }
 
 public trip(int tid , String n , int num){
 this.name= name;
 this.id=id ;
 passengers= new passenger [num] ;
 numOfpass=0;
    }
    
public boolean addPassenger (passenger p){
if(numOfpass<passengers.length){
 passengers[numOfpass]= p ;
  numOfpass++;

  return true ;}
 else
return false ;
            
 }
public String toString() {
        String str="name :" + " " + name + "\n" + "id :" + " " + id + "\n" + "the number of passenger:" +" " +numOfpass+ "\n" ;
       // str= str +"The Information of all passenger:" + "\n";
         for(int i=0 ; i<numOfpass;i++)
            str = str+ " " + passengers[i].toString();
        return str;
}}