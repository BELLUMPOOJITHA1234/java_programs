class Animal{
    void eat()
    {
        System.out.println("Animal can eat");
    }
    void makeSound()
    {
        System.out.println("Animal makes sound");
    }

}
class Dog extends Animal{
    void bark()
    {
        System.out.println("Dog barks");
    }
}


public class Inheritace {
    

    public static void main(String args[])
    {
       
        Dog d=new Dog();
        Animal d1=new Animal();
        d1.eat();
        d1.makeSound();
        d.eat();
        d.makeSound();
        d.bark();
       

    }
}
