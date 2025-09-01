public class passenger {
 private String name;
 private String mobileNo;
 private String email;

 public passenger(String n , String mNum , String email ) {
 name = n ;
 mobileNo = mNum;
 this.email = email;
 }
 public String toString() {
 return"name: " +  name +"\n"+ "mobileNo: " + mobileNo +"\n"+ "email : " + email ;
  }}