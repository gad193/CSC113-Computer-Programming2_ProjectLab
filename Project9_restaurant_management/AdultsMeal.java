public class AdultsMeal extends Meal implements Discount {
private int calories;
private double rate;

    public AdultsMeal(int c, int mealno, int p ,double r) {
        super(mealno, p);
        calories = c;
        rate = r;
    }

    public int getCalories() {
        return calories;
    }

    public double getRate() {
        return rate;
    }

    @Override
    public double DiscountedPrice() {
    double disPrice=0;
    disPrice = Price - (Price*rate);
    return disPrice;
    
    }}