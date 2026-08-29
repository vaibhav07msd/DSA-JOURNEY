public class Footballers {
    public static class football{
        // iss country ko ham chage nahi kar sakta hai final keyword ki vajah se.
      //  final String country = "France";
        static String country;
        String name;
        int Goals;
        int aasist;


    }
    public static void main(String[] args) {
        football f1 = new football();
       // we can not modify the country
   f1.country = "englnad";
        System.out.println(f1.country);
        football f2 = new football();
        // we can not modify the country
       // f2.country = "SouthAfrica";
        System.out.println(f2.country);
    }
}
