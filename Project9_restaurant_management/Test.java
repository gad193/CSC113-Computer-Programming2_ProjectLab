import java.io.*;
public class Test {
public static void main(String[] args) throws IOException , ClassNotFoundException {
   Meal[] mealsArray = new Meal[3];
   
      mealsArray[0] = new AdultsMeal(10001, 9, 420,0.5);
      mealsArray[1] = new AdultsMeal(10002, 15, 510,2.3);
      mealsArray[2] = new KidsMeal(10003, 12, "girl");
    
      Restaurant[] restaurantsArray =new Restaurant[3];
      restaurantsArray[0]= new Restaurant("Healthy Meals",1234);
      restaurantsArray[1]=new Restaurant("Best Pasta",1245);
      restaurantsArray[2]=new Restaurant("Yummy Burger",1247);
      
        //1.	Add all the meals in the mealsArray array Yummy Burger Restaurant.
        for (int i = 0; i < mealsArray.length; i++) {
         restaurantsArray[2].addMeal(mealsArray[i]);}
        
  
        //2.	Write the AdultsMeal information with their discounted price from Yummy Burger Restaurant into a text file named â€œAdultsmeals.txtâ€.            
    File f4 = new File("Adultsmeals.txt");
    FileOutputStream f5 = new FileOutputStream(f4);
    PrintWriter pw = new PrintWriter(f5);
    for (int i = 0; i < mealsArray.length; i++) {
    pw.print(mealsArray[i]);}
    
        //3.	Create three  RestaurantList objects : list , la , lk.
      RestaurantList list = new RestaurantList();
      RestaurantList la = new RestaurantList();
      RestaurantList lk = new RestaurantList();

        //4.	Insert all the restaurants in the restaurantsArray array to the list .
            for (int i = 0; i < 3; i++) {
            list.insetAtBack(restaurantsArray[i]); }
        //5.	Divide restaurants in list between list la and list lk.. 
      
      list.divideResturan(la, lk);
       
       //6.       Print list.
       
   list.print();
}}
