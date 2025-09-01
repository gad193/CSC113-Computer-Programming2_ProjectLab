import java.io.*;
public class Restaurant {
    
private String name;
   private int ID;
   private int nOfM;
   private char type;
   private Meal[] mArray=new Meal[100];

   public Restaurant(String n, int ID)
   {
      name=n;
      this.ID=ID;
   }

//adds the received meal to the restaurant in the first empty location of mArray
// return true if the add process is completed successfully, or false otherwise.
   public boolean addMeal(Meal m){   
   for (int i = 0; i < nOfM ; i++) {
   mArray[i]= m;
   nOfM++;
   return true;        
   }
   return false;
   }

//saves the restaurant AdultsMeal information and the discounted price in the text file named fName
//Note that, all possible exceptions should be handled (caught) in the method by printing their corresponding messages.
   
public void reportAdultsMeal(String fName){
try{
    File f1 = new File(fName);
    FileOutputStream f2 = new FileOutputStream(f1);
    ObjectOutputStream f3 = new ObjectOutputStream(f2);
    
    AdultsMeal m = null ;
    f3.writeObject(m.toString());
    f3.writeDouble(m.DiscountedPrice());
}catch (IOException ex) {
        
    }
   }

//This method sets the type of the restaurant to 'A' 
//if the number of adults meal in mArray is greater or equal than the number of kids. 
//Otherwise, it sets to 'K' 
   public void setRestaurantType(){
   for (int i = 0; i < nOfM; i++) {
   if(mArray[i] instanceof AdultsMeal && ((AdultsMeal)mArray[i]).MealNo >= ((KidsMeal)mArray[i]).MealNo) 
setType('A');       
}
setType('K');   

   }
   public String getName()
   {
      return name;
   }
   public int getID()
   {
      return ID;
   }
   public char getType()
   {
      return type;
   }

    public void setType(char type) {
        this.type = type;
    }
   
}
