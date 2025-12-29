class Student{
    //properties
    int rollnumber;
    String name;
    String branch;
    //behaviours
    void writeStudent()
        {
            System.out.println("A student can write.");
        }
    void canRead()
    {
        System.out.println("A student can read.");
    }
    void dispaly()
    {
        System.out.println("Rollnumber:"+rollnumber);
        System.out.println("Name:"+name);
        System.out.println("Branch:"+branch);
    }
}
public class Classex {
    public static void main(String args[])
    {
        Student s1=new Student();
        Student s2=new Student();
        s1.rollnumber=1;
        s1.name="Poojitha";
        s1.branch="AIML";
        s1.dispaly();
        s2.rollnumber=2;
        s2.name="janu";
        s2.branch="CSE";
        s2.dispaly();
        s1.canRead();
        s1.writeStudent();
        s2.canRead();
        s2.writeStudent();
        
    }
}
