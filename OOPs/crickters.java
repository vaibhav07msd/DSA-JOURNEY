public class crickters {
    public static class cricketers{
        String name; String type;
        int attack; int defense; int speed;
    }
    public static void main(String[] args) {
       cricketers c1 = new cricketers();
      c1.name = "chris gayle "; c1.attack = 94; c1.defense = 68;
        System.out.println(c1.name +"attack is "+ c1.attack +" and defense is "+c1.defense);
        cricketers c2 = new cricketers();
        c2.name = "sachin tendulkar "; c2.attack = 70; c2.defense = 96;
        System.out.println(c2.name +"attack is "+ c2.attack+" and defense is "+c2.defense);
           cricketers c3 = new cricketers();
           c3 = c2; // shallow copy
           c3.attack = 50;
        System.out.println("c3 is the shallow copy of c2 "+c2.attack);// c3 can control c2
        final int x = 19;
     // x can not assign a value because final keyword has a final value    x = 20; is not accessable

    }
}
