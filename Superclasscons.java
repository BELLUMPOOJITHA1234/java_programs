class Person
{
    String name="Suresh";
    void show()
    {
        System.out.println("Iam a person ");
    }
}
class Student extends Person
{
    String name="Ramesh";
    void show()
    {
        System.out.println("Iam a student ");
    }
    void display()
    {
        System.out.println("Name from child class:" + name);
        System.out.println("Name from parent class:" + super.name);
        show();
        super.show();
    }
}

public class Superclasscons {
    public static void main(String args[])
    {
        Student s=new Student();
        s.display();
    }
}
