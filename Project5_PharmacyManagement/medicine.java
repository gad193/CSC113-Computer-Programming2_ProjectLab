public abstract class medicine {

   protected int strength ;
   protected int usage ;
   protected int expDate ;

    public medicine(int strength, int usage, int expDate) {
        this.strength = strength;
        this.usage = usage;
        this.expDate = expDate;
    }
   public abstract boolean isExpired(int today);
   
   public void display(){
       System.out.println("strength = "+ strength + "\n usage = "+ usage + "\n expDate = "+ expDate);
   }
   
}