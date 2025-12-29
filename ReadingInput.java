import java.util.Scanner;
public class ReadingInput{
    public static void main(Stringexample[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter Input");
        byte b=sc.nextByte();
        short s=sc.nextShort();
        int i=sc.nextInt();
        long l=sc.nextLong();
        char c=sc.next().charAt(0);
        Stringexample s1=sc.next();
        sc.nextLine();
        Stringexample s2=sc.nextLine();
        System.out.println("Byte:"+b);
        System.out.println("short:"+s);
        System.out.println("int:"+i);
        System.out.println("long:"+l);
        System.out.println("char:"+c);
        System.out.println("Single string:"+s1);
        System.out.println("Collection of strings:"+s2);
    }
}
