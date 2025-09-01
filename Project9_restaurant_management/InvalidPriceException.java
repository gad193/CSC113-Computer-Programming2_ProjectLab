public class InvalidPriceException extends Exception {

    
    public InvalidPriceException() {
        super("“Invalid price , al price is set to 15 as a default.”");
    }

   
    public InvalidPriceException(String msg) {
        super(msg);
    }
}
