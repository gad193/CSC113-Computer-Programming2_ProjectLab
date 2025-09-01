public class Vehicle {

 private int modelNo ;
 private String manufacturer ;
 private int speed ;

    public Vehicle(int mno, String m, int s) throws NegativeNumberException {
        if(s<0) {
        String mass = "speed cannot be negative number";
            throw new NegativeNumberException(mass);
        }
        modelNo = mno;
        manufacturer = m;
        speed = s;
    }

    public int getModelNo() {
        return modelNo;
    }

    public void setModelNo(int modelNo) {
        this.modelNo = modelNo;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getSpeed() {
        return speed;
    }

public void setSpeed(int speed)throws NegativeNumberException {
this.speed = speed;

    }

public String toString() {
 return "vehicle= " + "modelNo= " + modelNo + ", manufacturer= " + manufacturer + ", speed= " + speed ;
    }
 
 
}
