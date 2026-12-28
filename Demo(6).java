public class Demo{
    public static void main(String[] args) {
        A a =new B();
        a.getX();
        //    Car car = new FuelCar();
//        car.start();
//        car.accelerate();
//        car.brake();
//    Car car = new FuelCar();
//        car.start();
//        car.accelerate();
//        car.brake();
    }
    }


//class Car{
//    private String type;
//    public void start(){
//        System.out.println("Engine is starting");
//    }
//    void accelerator(){
//        System.out.println("car  is accelerating");
//    }
//    void brake(){
//        System.out.println("car is stopping");
//    }
//}
// above is low level abstraction which is encapsulation
// high level abstraction is done by using abstract classes and interfaces

// abstract class Car {
//     void start() {
//         System.out.println("Car started");
//     }

//     abstract void accelerate();

//     abstract void brake();
// }

// class FuelCar extends Car {

//     @Override
//     void accelerate() {
//         System.out.println("Fuel car is accelerating");
//     }

//     @Override
//     void brake() {
//         System.out.println("Fuel car is stopping");
//     }

// }

// class ElectricCar extends Car {
//     @Override
//     void accelerate() {
//         System.out.println("Electric car is accelerating");
//     }

//     @Override
//     void brake() {
//         System.out.println("Electric car is stopping");
//     }

// }


//
//interface Car {
//    void start();
//
//    void accelerate();
//
//    void brake();
//}
//
//class FuelCar implements Car {
//
//    @Override
//    public void start() {
//        System.out.println("Fuel car has started");
//    }
//
//    @Override
//    public void accelerate() {
//        System.out.println("Fuel car is accelerating");
//    }
//
//    @Override
//    public void brake() {
//        System.out.println("Fuel car is stopping");
//    }
//
//}
//
//class ElectricCar implements Car {
//
//    @Override
//    public void start() {
//        System.out.println("Electric car has started");
//    }
//
//    @Override
//    public void accelerate() {
//        System.out.println("Electric car is accelerating");
//    }
//
//    @Override
//    public void brake() {
//        System.out.println("Electric car is stopping");
//    }

//}

//Static --> they belong to class and not to objects
// private methods cant be overriden
// final methods cannot be overriden

// Final --> class ??? --> you cannot create child of that class


// class A {
//     static void fun() {
//         System.out.println("Hello");
//     }

//     private void fun2() {
//         System.out.println("Hello");
//     }

//     final void fun3() {
//         System.out.println("Hello");
//     }
// }

// class B extends A {
//     static void fun() {
//         System.out.println("Bye");
//     }

//     // void fun3() {
//     //     System.out.println("Bye");
//     // }

// }

//Varables they cannot be polymorphic
class A {
    int x = 10;
    public void getX(){
        System.out.println(10);;
    }
}

class B extends A {
    int x=20;
   public  void  getX(){
       System.out.println(20);
    }
}




























