class Person{
    String name;
    Person(String name)
    {
        this.name=name;
    }
    void displayPerson()
    {
        System.out.println("Name: "+name);
        System.out.println("Iam a Person");
    }
}
class Employee extends Person{
    int empId;
    Employee(String name,int empId)
    {
        super(name);
        this.empId=empId;
    }
    void displayEmployee()
    {
        System.out.println("Employee ID: "+empId);
        System.out.println("Iam an Employee");
    }

}
class Manager extends Employee{
    Manager(String name,int empId)
    {
        super(name,empId);
    }
    void ManagerDetails()
    {
        System.out.println("Iam a Manager");
    }
}
public enum Inheritancemultilevel {
    ;
    public static void main(String args[])
    {
       Person p=new Person("Alice");
       p.displayPerson();
       Employee e=new Employee("Bob",100);
       e.empId=101;
       e.displayEmployee();
       Manager m=new Manager("Charlie",200);
       m.ManagerDetails();
    }
}
