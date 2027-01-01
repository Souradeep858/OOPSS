public class Demo {
    public static void main(String[] args) {
        // Autoboxing
        // int x = 10;
        // Integer y = x;  // autoboxing

        // System.out.println(x);
        // System.out.println(y);  // unboxing

        // //Unboxing
        // Integer a = 20; // Autoboxing
        // int b = a; // unboxing

        // System.out.println(a); // unboxing
        // System.out.println(b);
        // int x = 100;
        // int y = 100;

        // System.out.println(x == y);

        Integer a = 200;
        Integer b = 200;
        // a == b --> If a and b points to same reference

        System.out.println(a.equals(b)); // in object class equals also check for reference like == but intger class override that method and checks for value 
    }
}

//points about abstract classes
//1. Can abstract classes have constructors?  --> Yes
//2. Can abstract classes be final ? --> No
//3. Can abstract class have static methods/variables ? --> Yes
//4. Can abstract classes private methods ? --> yes but non abstract
//5. Can abstract classes have final methods ? --> yes but non abstract
//6. Can abstract classes have no abstract method ? --> Yes
