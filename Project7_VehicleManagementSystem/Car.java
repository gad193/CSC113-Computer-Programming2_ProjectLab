public class Car extends Vehicle {
    private String plateNo ;
    
    public Car(int mno, String m, int s , String pno) throws NegativeNumberException{
        super(mno , m , s);
        plateNo = pno ;
    }
public boolean checkPlate (int index , char ch){
    return plateNo.charAt(index)== ch ;
}

    public String getPlateNo() {
        return plateNo;
    }

    public void setPlateNo(String plateNo) {
        this.plateNo = plateNo;
    }

     public String toString() {
        return super.toString()+"car = " + "plateNo= " + plateNo ;
    }
 
}
