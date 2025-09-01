import java.io.Serializable;
public class Meal implements Serializable {
 protected int MealNo;
 protected int Price;

    public Meal(int mealno, int p) {
    MealNo = mealno;
    Price = p;
    
    try {
    if(Price<0 && Price<10 && Price> 20) 
    throw new InvalidPriceException("“Invalid price , al price is set to 15 as a default.”");
    
    } catch (InvalidPriceException e) {
    Price = 15;
    }
    }

    @Override
    public String toString() {
    return "Meal{" + "MealNo=" + MealNo + ", Price=" + Price + '}';
    }
 
}
