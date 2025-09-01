public class panadol extends medicine implements painKill {

    
    public panadol(int strength, int usage, int expDate) {
       super(strength , usage , expDate);
    }
    public double calDose( int w , int num)
    {
    
   return ( usage* strength * num) / w ;
    }
    
    
   public boolean isExpired(int today){
       if(expDate == today) {
           return true ;
        } else 
           return false;
       
   }
   
   public void display(){
   super.display();
   }
    }
