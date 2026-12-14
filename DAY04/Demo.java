public class Demo {
    public static void main(String[] args) {
        Student s1= new Student(21,001,"ADITYA");
        System.out.println(s1.college);


    }
}
 class Student{
    static String college;
    int age;
    int roll;
    String name;
    Student(int age , int roll, String name){
        this.age=age;
        this.roll=roll;
        this.name=name;
    }

    // static block for declaring values of static variables in cleaner way
    static {
        college="iit";
    }
}

// static can only acess variable or methods of another static 
// static can be used in variables , methods but not in parameters of a method , or a class in root level(can be done in nested level)
// final is used to convert a variable value in to a constant 
// we can use static and final together 






//class Random{
//    final double PI=3.14;
//}
class Teacher{
    static final double PI;
    static {
        PI=3.14;
    }
}

