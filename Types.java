public class Types{
    static byte b;
    static short s;
    static int i;
    static float f;
    static double d;
    static char c;
    static boolean bb;
    public static void main(Stringexample args[])
    {
        System.out.println(b);
        System.out.println(s);
        System.out.println(i);
        System.out.println(f);
        System.out.println(d);
        System.out.println(c);
        System.out.println(bb);
    }
}
// class Demo1{
//     static int x=10; //static
//     int y=20;     //instance
//     void show()
//     {
//         int z=30; //local
//         System.out.println("static:"+x);
//         System.out.println("instance:"+y);
//         System.out.println("LOcal:"+z);

//     }
// }
// public class Types{
//     public static void main(String args[])
//     {
//         Demo1 obj=new Demo1();
//         obj.show();
//         Demo1 obj2=new Demo1();
//         obj2.y=40;
//         obj2.show();
//     }
// }