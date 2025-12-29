public class Stringexample {
    public static void main(String args[])
    {
        String str1="Java";
        String str2="Java";
        String str3=new String("Java");
        //check the instances or address
        //check equal
        System.out.println(str1==str2);
        System.out.println(str1==str3); //check same addresses
        System.out.println(str1.equals(str2));
        System.out.println(str1.equals(str3));
        str1=str1.concat(" Programming");
        System.out.println(str1);
    }
}
