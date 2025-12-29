public class StringBuilder1 {
    public static void main(String args[])
    {
        StringBuilder sb=new StringBuilder();
        //capacity tella you the how many elements it can hold 
        //StringBuildername.capacity();
        System.out.println("Initial capacity : "+sb.capacity());
        sb.append("java programming abacdefghijklmnopqrstuvwxyz");
        System.out.println("Length:"+sb.length());
        System.out.println("new capacity :"+sb.capacity());
    }
}
