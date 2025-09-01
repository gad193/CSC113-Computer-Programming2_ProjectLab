public class Student
{
private String id , name ; 
private Contact contactInfo ;
private double mid1 , mid2 , finalExam ; 
private double GPA ; 
public Student (String ID, String Name, Contact conInfo, double m1 , double
m2 , 
 double f , double gpa)
{
if(ID.length() > 3)
{
System.out.println("The id "+ID+
 " length is more than 3,the extra characters must be skipped!");
 id =ID.substring(0,3) ;}
else
id=ID;
boolean x=false;
for (int i = 0; i < 3; i++) 
if(! Character.isDigit(id.charAt(i))){
x=true;
id = id.replace(id.charAt(i),'0');
}
if(x==true)
System.out.println("The id "+ID.substring(0,3) +" contains non-digit characters, the non-digits must be replaced!");
name = Name ;
contactInfo = conInfo;
mid1 = m1 ; 
mid2 = m2 ; 
this.finalExam = f ; 
GPA = gpa ;
}
public double getFinal()
{return finalExam;}
public Contact getContactInfo()
{return contactInfo;}
public void updateMark(double newMark, int index){
switch(index){
case 0:
if(newMark>30)
System.out.println("The new value for the Mid is more than 30, so cannot update!");
else
mid1 =newMark;
break;
case 1:
if(newMark>30)
System.out.println("The new value for the Mid is more than 30, so cannot update!");
else
mid2 =newMark;
break;
case 2:
if(newMark>40)
System.out.println("The new value for the Final is more than 40, so cannot update!");
else
finalExam = newMark;
break;
}
}
public void printStudent(){
System.out.printf("id: %-9s name: %6s GPA: %6.2f %n" ,id,name,GPA);
System.out.println("email: "+contactInfo.getEmail()+" mobile: "+contactInfo.getMobile());
System.out.println("mid1= "+ mid1 +" mid2= "+ mid2 +" Fainal= "+ finalExam ) 
;
System.out.println("--------------------------------------------");
}
}
