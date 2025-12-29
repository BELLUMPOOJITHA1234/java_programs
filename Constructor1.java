public class Constructor1 {
    int id;
    String name;
    int age;
    String branch;
    String phno;
    Constructor1()
    {
        System.out.println("default constructor");
    }
    Constructor1(int id)
    {
        this.id=id;
    }
    Constructor1(int id,String name)
    {
        this.id=id;
        this.name=name;
    }
    Constructor1(int id,String name,int age)
    {
        this(id,name);
        this.age=age;
    }
    Constructor1(int id,String name,int age,String branch)
    {
        this(id,name,age);
        this.branch=branch;
    }
    Constructor1(int id,String name,int age,String branch,String phno)
    {
        this(id,name,age,branch);
        this.phno=phno;
    }
    void display()
    {
        System.out.println("id: "+id);
        System.out.println("name: "+name);
        System.out.println("age: "+age);
        System.out.println("branch: "+branch);
        System.out.println("phno: "+phno);
    }
    public static void main(String args[])
    {
        Constructor1 obj1=new Constructor1();
        Constructor1 obj2=new Constructor1(1);
        Constructor1 obj3=new Constructor1(1,"pooji");
        Constructor1 obj4=new Constructor1(1,"pooji",20);
        Constructor1 obj5=new Constructor1(1,"pooji",20,"aiml");
        Constructor1 obj6=new Constructor1(1,"pooji",20,"aiml","836740");
        obj1.display();
        obj2.display();
        obj3.display();
        obj4.display();
        obj5.display();
        obj6.display();
    }
}