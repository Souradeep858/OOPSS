public class Demo{
    public static void main(String[] args) {
//        Payment p1=new Debit();
//        Payment p2=new Credit();
//        p1.pay();
//        Student s2=new Student();
//        MathConstant s1=new Student();
//        s1.fun();
//        Vehicle v = new Car();
//        v.drive();

        //Vehicle.brake();
        // can not access accelerate as it is private
//        D d = new D();
//        d.fun();
        C c = new C();
        c.fun();  //it will execute the class one (c) if want to execute interface one use super => A.super.fun();
    }
}
//interface Payment{
//    void pay();
//}
//class Credit implements Payment{
//    @Override
//    public void pay(){
//        System.out.println("payment by credit");
//    }
//}
//class Debit implements Payment{
//    @Override
//    public void pay(){
//        System.out.println("payment by debit");
//    }
//}
//
//interface MathConstant{
//    double PI_VALUE=3.14;
//    void fun();// Public static final takes automatically by jvm
//}
//class Student implements MathConstant{
//    @Override
//    public void fun(){
//        System.out.println(PI_VALUE);
//    }
//}
//
//// Multiple Inheritance --> Interfaces
//
//interface A {
//    void fun();
//}
//
//interface B {
//    void fun2();
//}
//
//class C implements A, B {
//    @Override
//    public void fun() {
//
//    }
//
//    @Override
//    public void fun2() {
//
//    }
//}
//
//// Interface inheritance
//interface Animal {
//    void eat();
//}
//
//interface Dog extends Animal {
//    void bark();
//}
//
//class StreetDog implements Dog {
//
//    @Override
//    public void eat() {
//        System.out.println("Eating");
//    }
//
//    @Override
//    public void bark() {
//        System.out.println("Barking");
//    }
//}
//
//interface Vehicle {
//    default void drive() {
//        System.out.println("Vehicle is driving");
//        accelerate();
//    }
//
//    static void brake() {
//        System.out.println("Vehicle is applying brake");
//    }
//
//    private void accelerate() {
//        System.out.println("Vehicle is Accelerating");
//    }
//}
//
//class Car implements Vehicle {
//    // @Override
//    // public void drive() {
//    //     System.out.println("Car is driving");
//    // }
//}
//// Diamond problem solved by interfaces
//
//interface A {
//    void fun();
//}
//
//interface B extends A {
//    default void fun() {
//        System.out.println("B");
//    }
//}
//
//interface C extends A {
//    default void fun() {
//        System.out.println("C");
//    }
//}
//
//class D implements B, C {
//    @Override
//    public void fun() {
//        System.out.println("D");
//    }
//}

// Java Resolution priority rule

interface A {
    default void fun() {
        System.out.println("Inside A interface");
    }
}

class B {
    public void fun() {
        System.out.println("Inside B class");
    }
}

class C extends B implements A {
    @Override
    public void fun() {
        System.out.println("Inside C class");
    }
}
