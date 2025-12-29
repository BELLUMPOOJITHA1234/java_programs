class Addition{
    static int add(int a,int b)
    {
        return a+b;
    }
    static int add(int a,int b,int c)
    {
        return a+b+c;
    }
    static double add(double a,double b)
    {
        return a+b;
    }
    static String add(String a,String b)
    {
        return a+b;
    }
    static double add(int a,double b,float c)
    {
        return a+b+c;
    }
}


public class Different_para {
    public static void main(String args[])
    {
        System.out.println(Addition.add(2,3));
        System.out.println(Addition.add(2,3,4));
        System.out.println(Addition.add(2.5,2.5));
        System.out.println(Addition.add("pooji","tha"));
        System.out.println(Addition.add(2,2.5,0.5f));
    }
}
