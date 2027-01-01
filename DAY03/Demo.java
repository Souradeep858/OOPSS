public class Demo {
    //    public static void main(String[] args) {
//       int x= 4;
//       int y=5;
//        System.out.println(x + " " + y);
//        add(x,y);
//        System.out.println(x + " " + y);
//}
//    static void add(int x, int y){
//        x+=10;
//        y+=10;
//    }
// this is call by value
    
    public static void main(String[] args) {
        Random r1 = new Random(4, 5);
        System.out.println(r1.x + " " + r1.y);
        add(r1);
        System.out.println(r1.x + " " + r1.y);
    }
    static void add(Random r){
        r.x += 10;
        r.y += 10;
    }

}
 class Random{
    int x;
    int y;
    Random(int x, int y){
        this.x=x;
        this.y=y;
        
    }
}
// there is no concept of call by reference in java 2nd one is also call by value but another way(object specific)

