public class basicsOFoopsORpassingObjectsTOmethod {
    public static class car {
        String name;
        int seats;
        double length;
        String type;
        int torque;
        // passing objects to method
        void print() {
            System.out.println(name + " " + length + " " + torque + " " + seats + " " + type);
        }
    }
    public static class student {
        String name;
        int rollno;
        double cgpa;
    }
    public static void main(String[] args) {
        student s = new student();
        s.name = "vaibhav";
        s.rollno = 90;
        s.cgpa = 8.5;
        System.out.println(s.name + " " + s.rollno + " " + s.cgpa);
        car c = new car();
        c.name = "Land cruiser";
        c.length = 2.15;
        c.seats = 7;
        c.type = "suv";
        c.torque = 750;
        c.print();
        // System.out.println(c.name+ " "+c.length+" " +c.torque+ " "+c.seats+" " +c.type);
        change(c);
        // System.out.println(c.seats)
        car c1 = new car();
        c1.name = "THAR"; c1.length = 1.55; c1.seats = 5; c1.type = "suv"; c1.torque = 220;
        c1.print();
        // System.out.println(c.name+ " "+c.length+" " +c.torque+ " "+c.seats+" " +c.type);
        change(c);
        // System.out.println(c.seats);
        car c2 = new car();
        c2.name = "Aaltoo"; c2.length = 1.00; c2.seats = 4; c2.type = "suv"; c2.torque = 150;
        c2.print();
        // System.out.println(c.name+ " "+c.length+" " +c.torque+ " "+c.seats+" " +c.type);
        change(c);
        // System.out.println(c.seats);
    }
    private static void change(car c) {
        // Java pass-by-reference nahi, pass-by-value use karta hai.
        // Object ko method me bhejne par uske reference ki copy pass hoti hai.
        // Reference ki copy aur original reference same object ko point karte hain,
        // isliye object ke fields ko change kar sakte hain.

        c.seats = 10;
    }
}