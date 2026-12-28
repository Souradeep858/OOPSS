public class Demo{
    public static void main(String[] args) {
//        Outer outer=new Outer();
//        Outer.Inner a= new Outer.Inner(outer);
//        a.fun();
//        A a=new A();
//        A.B b=a.new B();
//        b.fun();
//        Outer out=new Outer();
//        out.fun();
        A a=new A();
        a.fun();
        A b=new A(){
            @Override
            void fun(){
                System.out.println("hello no one");
            }
        };
        b.fun();
    }
}
//// 1. static nested class
//class Outer{
//    static int x=5;
//    int y=8;
//   static  class Inner{
//       Outer outer;
//       Inner(Outer outer){
//           this.outer=outer;
//       }
//        void fun(){
//            System.out.println("hello");
//            System.out.println(x);
//            System.out.println(outer.y);
//        }
//
//    }
//}
    // 2. inner class
//class A{
//    int x=20;
//    class B{
//        int x=30;
//         void fun(){
//             System.out.println("hello there");
//             System.out.println(x);
//        }
//    }
//}

// 3. local class
//    class Outer{
//        void fun(){
//            class Local{
//                void greet(){
//                    System.out.println("hello");
//                }
//            }
//            Local local = new Local();
//            local.greet();
//        }
//}

// 4, anoynmous class
class A{
    void fun(){
        System.out.println("hello eveyone");
    }
}








