public class constructors {
    public static  class car{
        int seats;
        String name;
        double length;
        // DEFAULT CONSTRUCTOR
        // Isme koi parameter nahi hai.
        // Object banate waqt automatically call hota hai.
        car(){
            System.out.println("default constructor ");
        }
        // PARAMETERIZED CONSTRUCTOR
        // Is constructor mein values parameters ke through
        // object ke andar initialize kar rahe hain.
        car(int seats , String name , double length){
            // 'this.seats' = object ka instance variable
            // 'seats' = constructor ka parameter
            this.seats = seats;
            this.length = length;
            this.name = name;
        }
        // CONSTRUCTOR OVERLOADING
        // Same class mein same naam ke multiple constructors
        // ho sakte hain, bas unke parameters different hone chahiye.
        car(String n , int x , double l){
            seats = x;
            length = l;
            name = n;
        }
        void print(){
            System.out.println(name+" "+seats+" "+length);
        }
    }
    public static void main(String[] args) {
        car c1 = new car(7, "Land cruisor" , 4.21);
        System.out.println(c1.name);
        c1.print();
        car c2 = new car( "Lord Aaltoo" ,100,  10.21);
        c2.print();

    }
}
