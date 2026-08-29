// public class polymorphism {
// public static class Dog{
//    void speak(){
//        System.out.println("bhau bhau");
//    }
// }
// public static class cat{
//        void speak(){
//            System.out.println("Meow Meow");
//        }
//    }
//    public static class lion{
//        void speak(){
//            System.out.println("jaan se maar dunga ");
//        }
//    }
//    public static class human{
//        void speak(){
//            System.out.println("jai mata di ");
//        }
//    }
//    public static void main(String[] args) {
//          lion sher = new lion();
//          cat kitty = new cat();
//          Dog Oscar = new Dog();
//          human vaibhav = new human();
//          human→ reference ka TYPE
//           vaibhav → reference variable
//         new human() → actual OBJECT
//          vaibhav.speak();
//          sher.speak();
//          kitty.speak();
//          Oscar.speak();
//    }
// }
public class polymorphismMethodsOverRiding {
    // parent class of vechile
    public static class vechle{
        void start() {
            System.out.println("vechile starts with ");
        }
    }
    public static class bike extends vechle{
        @Override
        void start() {
            System.out.println("bike starts with kick");
        }
    }
    public static class car extends vechle{
        @Override
        void start() {
            System.out.println("bike starts with key");
        }
    }
    public static class Electriccar extends vechle{
        @Override
        void start() {
            System.out.println("bike starts silently");
        }
    }
    // Parent class
    public static class Animal {
        void speak() {
            System.out.println("Animal speaks");
        }
    }

    // Dog is an Animal
    public static class Dog extends Animal {
        // Parent ke speak() ko override kar raha hai
        @Override
        void speak() {
            System.out.println("Bhau Bhau");
        }
    }

    // Cat is an Animal
    public static class Cat extends Animal {
        @Override
        void speak() {
            System.out.println("Meow Meow");
        }
    }
    // Lion is an Animal
    public static class Lion extends Animal {
        @Override
        void speak() {
            System.out.println("Roar Roar");
        }
    }
    // Human is also an Animal
    public static class Human extends Animal {
     @Override
        void speak() {
            System.out.print("Jai Mata Di");
        }
    }
    public static void main(String[] args) {
        // vechile refernce bana rahe hai.
        // v koi object nahi hai
        // v ek reference varible hai
        vechle v;
        // yaha pe bike ek objec hai
        v = new bike();
        v.start();
        // car bhi ek object hai
        v = new car();
        v.start();
        // Electric car bhi ek object hai
        v = new Electriccar();
        v.start();
       //  Animal reference bana rahe hain
        Animal a;
//         Reference Animal ka hai,
//         lekin actual object Dog ka hai
        a = new Dog();
        a.speak();       // Bhau Bhau
//        Same Animal reference,
//         ab actual object Cat ka hai
        a = new Cat();
        a.speak();       // Meow Meow
        // Ab actual object Lion ka hai
        a = new Lion();
        a.speak();       // Roar Roar
      //   Ab actual object Human ka hai
        a = new Human();
        a.speak();       // Jai Mata Di
    }
}