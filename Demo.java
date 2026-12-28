//// Encapsulation
//
//public class Demo{
//    public static void main(String[] args) {
//        BankAccount a= new BankAccount();
//        a.deposit(200);
//        a.withdraw(100);
//        a.getBalance();
//    }
//}
//class BankAccount{
//    private int balance;
//    public void deposit(double amount){
//        balance+=amount;
//    }
//    public void withdraw(double amount){
//        balance-=amount;
//    }
//    public void getBalance(){
//        System.out.println(balance);
//    }
//}

    // Inehritence (1. SIMPLE INHERITENCE)
public class Demo{
    public static void main(String[] args) {
//        Enggstudent e1=new Enggstudent();
//        e1.markAttendance();
//        e1.attendanceLab();
//        Enggstudent e1=new Enggstudent();
//        e1.name="aditya";
//        e1.age=20;
//        e1.print();

        Enggstudent e2=new Enggstudent("ADITYA",23,101,"UIT");
        e2.print();
    }
}

//class Student{
//    String name;
//    int age;
//    void markAttendance(){
//        System.out.println("Attendance is marked");
//    }
//}
//class Enggstudent extends Student{
//    void attendanceLab(){
//        System.out.println("Lab attendance is marked");
//    }
//}

//TYPES OF INHERITENCE
//2. MULTILEVEL
//class Student{
//    String name;
//    int age;
//}
//class Enggstudent extends Student{
//    void attendaceLab(){
//        System.out.println("lab attendance is marked");
//    }
//}
//class Diplomastudent extends Enggstudent{
//    void attendanceDlab(){
//        System.out.println("diploma lab attendance is marked");
//    }
//}

// 3. HEIREARCHICAL
//class Student{
//    String name;
//    int age;
//}
//class Enggstudent extends Student{
//    void attendaceLab(){
//        System.out.println("lab attendance is marked");
//    }
//}
//class Medstudent extends Student{
//    void attendanceHospital(){
//        System.out.println("hospital attendance is marked");
//    }
//}


// super = store the reference of the parent class

class Student{
    String name;
    int age;
    int roll;
    Student(String name,int age , int roll){
        this.name=name;
        this.age=age;
        this.roll=roll;
    }
    void fun(){
        System.out.println("hello");
    }

}
class Enggstudent extends Student{
    String college;
    int age;
    void print(){
        System.out.println(super.name + " " + super.age );
        super.fun();
    }
    Enggstudent(String name,int age , int roll,String college){
        super(name,age,roll);
        this.college=college;
    }
}
