import java.io.ObjectInput;
import java.lang.*;
public class Demo{
    public static void main(String[] args) throws CloneNotSupportedException{
        Student s1=new Student();
        s1.name="aditya";
        s1.age=23;
//        System.out.println(s1.toString());
//        Student s3=new Student();
//        s3.name="aditya";
//        s3.age=22;
//        System.out.println(s1.equals(s3));
//        Student s1=new Student();
//        s1.name="aditya";
//        s1.age=24;
//        Student s2=new Student();
//        s2.name="aditya";
//        s2.age=24;
//        System.out.println(s1.hashCode()==s2.hashCode());
//        System.out.println(s1.getClass().getName());
//        System.out.println(s1 instanceof Student);
//        System.out.println(s1 instanceof Object);

        Student s4=(Student) s1.clone();
        System.out.println(s4.name);
        System.out.println(s4.age);
    }
}
class Student implements Cloneable{
    String name;
    int age;
    @Override
    public String toString(){
        return(name+" "+ age );
    }
    @Override
    public boolean equals(Object obj){
        Student s2=(Student)obj;
        return(this.name==s2.name && this.age==s2.age);
    }
    @Override
    public int hashCode(){
        int result=17;
        result=result*31+age;
        result=result*31+name.hashCode();
        return result;
    }
    @Override
    protected Object clone() throws CloneNotSupportedException{
        return super.clone();

    }
}
