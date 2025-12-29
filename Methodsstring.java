public class Methodsstring {
    public static void main(String Args[])
    {
        String str1="Java Programming";
        String str2="python programming";
        String str3="JAVA PROGRAMMING";
        String str4="python";
        String str5="java is fun,java is powerful language";
        //length
        System.out.println(str1.length());  //non.static method
        //charAt
        System.out.println(str2.charAt(7)); //p
        //equals
        System.out.println(str1.equals(str3));
        //equals ignore case
        System.out.println(str1.equalsIgnoreCase(str3));
        //indexof
        System.out.println(str1.indexOf('a'));
        //lastindexof
        System.out.println(str1.lastIndexOf('a'));
        //replace
        System.out.println(str1.replace('a','@'));
        //replacefirst
        System.out.println(str5.replaceFirst("java","python"));
        //replace all
        System.out.println(str1.replaceAll("@","#"));
        //to uppercase
        System.out.println(str4.toUpperCase());
        //to lowercase
        System.out.println(str5.toLowerCase());
    }
}
