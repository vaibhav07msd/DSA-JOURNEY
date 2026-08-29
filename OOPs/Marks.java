import java.util.Arrays;

public class Marks {
    public static class studentdata{
        String name;
        int [] marks;
        int roll;
        studentdata(int [] s){
          //  marks = s;
           marks = Arrays.copyOf(s,s.length);
        }
        studentdata(int s ){
            marks = new int[s]; // deep copy jaye gi ab s1.marks 85 hi rahe ga
        }
    }
    public static void main(String[] args) {
        int [] arr = {87, 85 , 89 , 26 , 78};
        studentdata s1 = new studentdata(arr);
        s1.marks[1] = 50; // shallow copy
        // deep copy 85
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        studentdata s2 = new studentdata(2);
        s2.marks[0] = 90;
        s2.marks[1] = 85;
        System.out.println(s2.marks[0]);

    }
}
