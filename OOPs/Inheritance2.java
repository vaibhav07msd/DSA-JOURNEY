//MULTILEVEL INHERTIANCE
class vechiles{
    int speed; int wheels; int speeed;
}
class motorvechiles extends vechiles{  //  motorvechiles is the child of vechiles
    int engien;
}
class  Aircrafts extends vechiles{  // Aircrafts is the grandchild of vechiles
    int rotors;
}
public class Inheritance2 {
    public static void main(String[] args) {
    vechiles v = new vechiles();
    v.speed = 320; System.out.println("top speed is "+v.speed); v.wheels = 4; System.out.println("maximum wheels "+v.wheels);
    Aircrafts  a = new Aircrafts();
    a.rotors = 5; System.out.println("rotors is "+a.rotors);
   motorvechiles m = new motorvechiles();
   m.engien = 1; System.out.println("minimum engiens on the motor vechile is "+m.engien);
    }
}
