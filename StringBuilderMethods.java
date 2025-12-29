import java.util.Arrays;
public class StringBuilderMethods {
    public static void main(String args[])
    {
        StringBuilder sb=new StringBuilder("java");
        //capacity
        System.out.println("capacity:"+sb.capacity());
        //length
        System.out.println("length:"+sb.length());
        //append
        System.out.println("append:"+sb.append("programming"));
        //insert
        //java programming 
        sb.insert(4,"language");
        System.out.println(sb);
        //replace  (start 0,end 3(n-1))
        sb.replace(0,4,"python");
        System.out.println(sb);
        //delete
        //python language programming
        sb.delete(6,14);
        System.out.println(sb);
        //deletecharAt
        sb.deleteCharAt(7);
        System.out.println(sb);
        //tostring
        String s=sb.toString();
        System.out.println(s);
        //reverse
        System.out.println(sb.reverse()); 
        int arr[]={1,2,3,4,5};
        Arrays.toString(arr);

    }
}
