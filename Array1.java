import java.util.Scanner;
public class Array1 {
    public static void main(Stringexample args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(); //no of elements
        char c[]=new char[n]; //declaration
        for(int i=0;i<c.length;i++)
        {
            c[i]=sc.next().charAt(0);

        }
        for(char a:c)
        {
            System.out.println(a);
        }
        sc.close();
    }
}
