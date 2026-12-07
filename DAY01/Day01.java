public class Demo {
    public static void main(String[] args) {
        Student s1= new Student();
        s1.name="Aditya";
        s1.age=22;
        s1.roll=101;
        s1.college="UIT";

        Student s2=new Student();
        s2.name="Partha";
        s2.age=21;
        s2.roll=102;
        s2.college="UIT";

        s1.markAttendance();
        s1.print();

        s2.markAttendance();
        s2.print();
    }
}

class Student{
    String name;
    int age;
    int roll;
    String college;
    void markAttendance(){
        System.out.println("Attendance marked by " + name);
    }
    void print(){
        System.out.println(" Name is " + name + " age is " + age + " roll number is " + roll + " and college is " + college);
    }
}

