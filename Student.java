import java.util.Scanner;
public class Student{
    public static void main(Stringexample[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter input");
        int roll=sc.nextInt();
        sc.nextLine();
        Stringexample name=sc.nextLine();
        char sec=sc.next().charAt(0);
        float cgpa=sc.nextFloat();
        System.out.println("roll:"+roll);
        System.out.println("name:"+name);
        System.out.println("sec:"+sec);
        System.out.println("cgpa:"+cgpa);
    }   
}
