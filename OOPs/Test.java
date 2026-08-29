// ============================================================
// TEST: ACCESSING A CLASS FROM ANOTHER JAVA FILE
// ============================================================
//
// calculator class MethodsOverloading.java mein bani hui hai.
//
// Yahan hum check kar rahe hain ki kya hum calculator class ko
// doosri Java file (Test.java) se access karke uska object bana
// sakte hain.
//
// Dono files same package mein hain, isliye calculator class
// ko directly access kiya ja sakta hai.
//
// Ye Method Overloading ka test bhi hai, kyunki calculator ke
// overloaded mul() methods ko yahan se call kar rahe hain.
// ============================================================
public class Test {
        public static void main(String[] args) {
            // MethodsOverloading.java mein bani calculator class
            // ka object doosri file se create kar rahe hain.
            calculator c = new calculator();
            // calculator ka overloaded mul(int, int) method call.
            // Expected output: 50
            System.out.println(c.mul(5, 10));
        }
    }

