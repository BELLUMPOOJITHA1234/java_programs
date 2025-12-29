public class Constructor {
    int id;
    String name;
    int age;
    Constructor()
    {
        System.out.println("Default Constructor");
    }
    Constructor(int i,String s) //parametrised contructor
    {
        id=i;
        name=s;
    }
    Constructor(int i)
    {
        id=i;
    }
    Constructor(int i,String n,int a)
    {
        id=i;
        name=n;
        age=a;
    }
    void dispaly()
    {
        System.out.println("id: "+id+" name: "+name+" Age: "+age);
    }
    public static void main(String args[])
    {
        Constructor obj1=new Constructor();
        Constructor obj2=new Constructor(1);
        Constructor obj3=new Constructor(1,"pooji");
        Constructor obj4=new Constructor(1,"pooji",20);
        obj1.dispaly();
        obj2.dispaly();
        obj3.dispaly();
        obj4.dispaly();
    }
}
