public class complexNuber {
    public static class complex{
        int x; int y;
        complex(int x , int y){
           this.x = x;
           this.y = y;
        }
         void print(){
             if(y>=0) System.out.println(x+" + "+(y)+"i");
             else System.out.println(x+" - "+-(y)+"i");
         }
         void add(complex c2){
           x += c2.x;
           y += c2.y;
        }
        void mul(complex c1){
            x = x*c1.x - y*c1.y;
            y *= x*c1.y + y*c1.x;
        }
    }
    public static void main(String[] args) {
        complex c1 = new complex(2,-5);
        complex c2 = new complex(3,4);
       // c1.print(); c2.print();
      //  c1.add(c2);
       // c1.print(); c2.print();
        c2.mul(c1);
        c1.print(); c2.print();
    }
}
