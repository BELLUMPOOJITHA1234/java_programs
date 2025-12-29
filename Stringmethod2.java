import java.util.Arrays;
public class Stringmethod2 {
    public static void main(String args[])
    {
        String s1=" java Programming ";
        String s2="Language";
        String s3="Java is fun,java is powerful language";
        //trim
        System.out.println(s1);
        s1=s1.trim();
        System.out.println(s1);
        //substring
        System.out.println(s1.substring(3));
        System.out.println(s1.substring(5,13));
        //contains
        System.out.println(s3.contains("java"));
        //compare to
        System.out.println(s1.compareTo(s2));
        char ch[]=s2.toCharArray();
        System.out.println(Arrays.toString(ch));
        //split
        String str[]=s3.split(" ");
        for(String s:str)
        {
            System.out.println(s+" ");
        }
        //or split
        System.out.println(Arrays.toString(str));
        //concate
        s1=s1.concat(s2);
        System.out.println(s1);
        //is empty
        System.out.println(s1.isEmpty());

    }
}
