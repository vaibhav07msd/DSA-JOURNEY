class students{
  String name;  // default value is null
private int roll = 100; // defalut value is 0
  double cgpa;  // defalut value is 0.0
  public void print(){ // getter
         System.out.println(name+" "+roll+" "+cgpa);
     }
     int getroll(){ //
      return roll;
    }
    void setRoll(int x ){ // setter
      if(x>0)
       roll = x;
    }
//     public void p(){
//         print();
//     }
}
public class PrivateKeyword {
    public static void main(String[] args) {
        students s = new students();
        s.print();
        s.cgpa = 8.4; s.name = "vaibhav";  // s.roll = 100;
        // System.out.println("your cgpa is "+s.cgpa);
       // System.out.println("your name is "+s.name);
        // roll has private access in students
        // so it can't be access or print
       //  System.out.println(s.roll);
        s.print();
        // getter
 System.out.println("getter banaya hai roll k liye jo roll ko print kare ga ");  System.out.println(s.getroll());
       // setter
        System.out.println("ab hum roll ko set bhi kar sakte hai ");
        s.setRoll(45); System.out.println(s.getroll());
    }
}
